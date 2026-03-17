import { useEffect, useMemo, useRef, useState } from "react";
import {
  getResults,
  getResultDetail,
  createConversationFromResult,
  getConversationMessages,
  sendChatMessage,
} from "../api/api.js";
import "./ResultPage.css";
function formatDate(dateString) {
  if (!dateString) return "-";
  return new Date(dateString).toLocaleString("tr-TR");
}

export default function ResultPage() {
  const [results, setResults] = useState([]);
  const [selectedResult, setSelectedResult] = useState(null);
  const [hideUnfinished, setHideUnfinished] = useState(true);
  const [sortOrder, setSortOrder] = useState("newest");
  const [loading, setLoading] = useState(true);
  const [detailLoading, setDetailLoading] = useState(false);
  const [errorText, setErrorText] = useState("");
  const [conversation, setConversation] = useState(null);
  const [messages, setMessages] = useState([]);
  const [chatInput, setChatInput] = useState("");
  const [chatLoading, setChatLoading] = useState(false);
  const [sendingMessage, setSendingMessage] = useState(false);
  const [chatError, setChatError] = useState("");

  const messagesEndRef = useRef(null);

  useEffect(() => {
    messagesEndRef.current?.scrollIntoView({ behavior: "smooth" });
  }, [messages]);

  useEffect(() => {
    async function loadResults() {
      try {
        const data = await getResults();
        setResults(data);
      } catch (error) {
        console.error(error);
        setErrorText("Sonuçlar yüklenirken hata oluştu.");
      } finally {
        setLoading(false);
      }
    }

    loadResults();
  }, []);
  useEffect(() => {
  if (!selectedResult) return;

  const status = selectedResult.analysisStatus;
  if (status !== "PENDING" && status !== "PROCESSING") return;

  const interval = setInterval(async () => {
    try {
      const data = await getResultDetail(selectedResult.profileResultId);
      setSelectedResult(data);

      if (data.analysisStatus !== "PENDING" && data.analysisStatus !== "PROCESSING") {
        clearInterval(interval);
      }
    } catch (error) {
      console.error(error);
      clearInterval(interval);
    }
  }, 2500);

  return () => clearInterval(interval);
}, [selectedResult]);

  const filteredResults = useMemo(() => {
    let copy = [...results];

    if (hideUnfinished) {
      copy = copy.filter((item) => item.finished);
    }

    copy.sort((a, b) => {
      const dateA = new Date(a.finishedAt || a.startedAt).getTime();
      const dateB = new Date(b.finishedAt || b.startedAt).getTime();

      return sortOrder === "newest" ? dateB - dateA : dateA - dateB;
    });

    return copy;
  }, [results, hideUnfinished, sortOrder]);
  async function handleSendMessage() {
    if (!conversation?.id || !chatInput.trim() || sendingMessage) return;

    const content = chatInput.trim();
    setChatInput("");
    setSendingMessage(true);
    setChatError("");

    try {
      const reply = await sendChatMessage(conversation.id, content);

      if (!reply?.userMessage || !reply?.assistantMessage) {
        throw new Error("Mesaj cevabı beklenen formatta gelmedi.");
      }

      setMessages((prev) => [
        ...(Array.isArray(prev) ? prev : []),
        reply.userMessage,
        reply.assistantMessage,
      ]);
    } catch (error) {
      console.error(error);
      setChatError(error.message || "Mesaj gönderilirken hata oluştu.");
      setChatInput(content);
    } finally {
      setSendingMessage(false);
    }
  }           
  async function handleStartChat() {
    if (!selectedResult?.profileResultId) return;

    try {
      setChatLoading(true);
      setChatError("");

      const convo = await createConversationFromResult(selectedResult.profileResultId);

      if (!convo || !convo.id) {
        throw new Error("Conversation oluşturulamadı.");
      }

      setConversation(convo);

      const data = await getConversationMessages(convo.id);
      setMessages(Array.isArray(data) ? data : []);
    } catch (error) {
      console.error(error);
      setConversation(null);
      setMessages([]);
      setChatError(error.message || "Sohbet başlatılırken hata oluştu.");
    } finally {
      setChatLoading(false);
    }
  }
  async function handleSelectResult(profileResultId) {
    setConversation(null);
    setMessages([]);
    setChatError("");
    setChatInput("");
    try {
      setDetailLoading(true);
      const data = await getResultDetail(profileResultId);
      setSelectedResult(data);
    } catch (error) {
      console.error(error);
      setErrorText("Sonuç detayı yüklenirken hata oluştu.");
    } finally {
      setDetailLoading(false);
    }
  }

  return (
    <div className="results-page">
      <div className="results-wrapper">
        <div className="results-header">
          <div>
            <h1>Results</h1>
            <p>Geçmiş test sonuçlarını burada inceleyebilirsin.</p>
          </div>

          <div className="results-controls">
            <label className="toggle-row">
              <input
                type="checkbox"
                checked={hideUnfinished}
                onChange={(e) => setHideUnfinished(e.target.checked)}
              />
              <span>Tamamlanmamış testleri gizle</span>
            </label>

            <select
              value={sortOrder}
              onChange={(e) => setSortOrder(e.target.value)}
              className="sort-select"
            >
              <option value="newest">En yeni</option>
              <option value="oldest">En eski</option>
            </select>
          </div>
        </div>

        {errorText && <div className="results-error">{errorText}</div>}

        <div className="results-layout">
          <div className="results-list-panel">
            <h2>Test Geçmişi</h2>

            {loading ? (
              <p>Sonuçlar yükleniyor...</p>
            ) : filteredResults.length === 0 ? (
              <p>Gösterilecek test sonucu bulunamadı.</p>
            ) : (
              <div className="results-list">
                {filteredResults.map((item) => (
                  <button
                    key={item.profileResultId}
                    className={`result-card ${
                      selectedResult?.profileResultId === item.profileResultId ? "active" : ""
                    }`}
                    onClick={() => handleSelectResult(item.profileResultId)}
                  >
                    <div className="result-card-top">
                      <strong>Test #{item.profileResultId}</strong>
                      <span className={item.finished ? "badge success" : "badge pending"}>
                        {item.finished ? "Finished" : "Unfinished"}
                      </span>
                    </div>

                    <div className="result-card-body">
                      <p><strong>Başlangıç:</strong> {formatDate(item.startedAt)}</p>
                      <p><strong>Bitiş:</strong> {formatDate(item.finishedAt)}</p>
                      <p><strong>Cevap Sayısı:</strong> {item.answerCount}</p>
                    </div>
                  </button>
                ))}
              </div>
            )}
          </div>

          <div className="results-detail-panel">
            <h2>Result Detail</h2>

            {detailLoading ? (
              <p>Detay yükleniyor...</p>
            ) : !selectedResult ? (
              <p>Soldan bir test sonucu seç.</p>
            ) : (
              <div className="result-detail-card">
                <div className="detail-meta">
                  <p><strong>ID:</strong> {selectedResult.profileResultId}</p>
                  <p><strong>Started:</strong> {formatDate(selectedResult.startedAt)}</p>
                  <p><strong>Finished:</strong> {formatDate(selectedResult.finishedAt)}</p>
                  <p><strong>Status:</strong> {selectedResult.finished ? "Finished" : "Unfinished"}</p>
                  <p><strong>Answer Count:</strong> {selectedResult.answerCount}</p>
                </div>

                <div className="analysis-section">
                  <h3>AI Personality Analysis</h3>
                  <p><strong>Analysis Status:</strong> {selectedResult.analysisStatus || "NOT_CREATED"}</p>

                  {selectedResult.analysisStatus === "PENDING" ||
                  selectedResult.analysisStatus === "PROCESSING" ? (
                    <p>AI analizi hazırlanıyor...</p>
                  ) : selectedResult.analysisStatus === "FAILED" ? (
                    <p>AI analizi oluşturulurken hata oluştu.</p>
                  ) : selectedResult.analysis ? (
                    <>
                      <div className="analysis-block">
                        <h4>Summary</h4>
                        <p>{selectedResult.analysis.summary}</p>
                      </div>

                      <div className="analysis-block">
                        <h4>Strengths</h4>
                        <ul>
                          {selectedResult.analysis.strengths?.map((item, index) => (
                            <li key={index}>{item}</li>
                          ))}
                        </ul>
                      </div>

                      <div className="analysis-block">
                        <h4>Risks</h4>
                        <ul>
                          {selectedResult.analysis.risks?.map((item, index) => (
                            <li key={index}>{item}</li>
                          ))}
                        </ul>
                      </div>

                      <div className="analysis-block">
                        <h4>Social Style</h4>
                        <p>{selectedResult.analysis.socialStyle}</p>
                      </div>

                      <div className="analysis-block">
                        <h4>Work Style</h4>
                        <p>{selectedResult.analysis.workStyle}</p>
                      </div>

                      <div className="analysis-block">
                        <h4>Development Tips</h4>
                        <ul>
                          {selectedResult.analysis.developmentTips?.map((item, index) => (
                            <li key={index}>{item}</li>
                          ))}
                        </ul>
                      </div>

                      <div className="analysis-block">
                        <h4>Confidence Note</h4>
                        <p>{selectedResult.analysis.confidenceNote}</p>
                      </div>
                    </>
                  ) : (
                    <p>Henüz AI analizi üretilmedi.</p>
                  )}
                </div>

                <div className="scores-section">
                  <h3>Trait Scores</h3>

                  {selectedResult.scores?.length > 0 ? (
                    <div className="scores-grid">
                      {selectedResult.scores.map((score, index) => (
                        <div key={index} className="score-card">
                          <strong>{score.traitCode}</strong>
                          <span>{score.traitName}</span>
                          <span>Tür: {score.traitType}</span>
                          <span>Toplam: {score.totalScore.toFixed(2)}</span>
                          <span>Ortalama: {score.averageScore.toFixed(2)}</span>
                          <span>Cevap: {score.answeredCount}</span>
                        </div>
                      ))}
                    </div>
                  ) : (
                    <p>Bu sonuç için skor bulunamadı.</p>
                  )}
                </div>
                <div className="chat-section">
                  <div className="chat-section-header">
                    <div>
                      <h3>Neo Chat</h3>
                      <p>Seçtiğin test sonucu üzerinden kişiselleştirilmiş sohbet başlat.</p>
                    </div>

                    {!conversation ? (
                      <button
                        className="chat-start-btn"
                        onClick={handleStartChat}
                        disabled={!selectedResult || chatLoading}
                      >
                        {chatLoading ? "Hazırlanıyor..." : "Bu sonuçla sohbet et"}
                      </button>
                    ) : (
                      <span className="chat-badge">Sohbet aktif</span>
                    )}
                  </div>

                  {chatError && <div className="chat-error">{chatError}</div>}

                  {!conversation ? (
                    <div className="chat-empty-state">
                      <p>
                        Bu sonuca dair daha derin konuşmak, güçlü yönlerini tartışmak veya günlük
                        hayattaki yansımalarını keşfetmek için sohbeti başlat.
                      </p>
                    </div>
                  ) : (
                    <>
                      <div className="chat-messages">
                        {Array.isArray(messages) && messages.length === 0 ? (
                            <p className="chat-placeholder">Henüz mesaj yok.</p>
                          ) : Array.isArray(messages) ? (
                            messages.map((msg) => (
                              <div
                                key={msg.id}
                                className={`chat-message ${
                                  msg.role === "USER"
                                    ? "user"
                                    : msg.role === "SYSTEM"
                                    ? "system"
                                    : "assistant"
                                }`}
                              >
                                <div className="chat-message-meta">
                                  <span>
                                    {msg.role === "USER"
                                      ? "Sen"
                                      : msg.role === "SYSTEM"
                                      ? "Neo Context"
                                      : "Neo"}
                                  </span>
                                </div>
                                <div className="chat-bubble">
                                  <p>{msg.content}</p>
                                </div>
                              </div>
                            ))
                          ) : (
                            <p className="chat-placeholder">Mesajlar şu anda yüklenemedi.</p>
                          )}
                        <div ref={messagesEndRef} />
                      </div>

                      <div className="chat-input-row">
                        <textarea
                          value={chatInput}
                          onChange={(e) => setChatInput(e.target.value)}
                          placeholder="Mesela: Bu sonuç günlük ilişkilerimde nasıl görünür?"
                          rows={3}
                          disabled={sendingMessage}
                        />
                        <button
                          className="chat-send-btn"
                          onClick={handleSendMessage}
                          disabled={!chatInput.trim() || sendingMessage}
                        >
                          {sendingMessage ? "Gönderiliyor..." : "Gönder"}
                        </button>
                      </div>
                    </>
                  )}
                </div>
              </div>

            )}
          </div>
        </div>
      </div>
    </div>
  );
}