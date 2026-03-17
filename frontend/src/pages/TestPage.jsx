import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { getSession, startTest, submitAnswer } from "../api/api";

const likertOptions = [
  { value: 1, label: "1" },
  { value: 2, label: "2" },
  { value: 3, label: "3" },
  { value: 4, label: "4" },
  { value: 5, label: "5" },
];

export default function TestPage() {
  const navigate = useNavigate();

  const [session, setSession] = useState(null);
  const [selectedAnswer, setSelectedAnswer] = useState(null);
  const [loading, setLoading] = useState(true);
  const [submitting, setSubmitting] = useState(false);
  const [errorText, setErrorText] = useState("");

  const userId = localStorage.getItem("userId");
  const username = localStorage.getItem("username");

  useEffect(() => {
    async function initializeTest() {
      if (!userId) {
        navigate("/login");
        return;
      }

      try {
        const savedProfileResultId = localStorage.getItem("profileResultId");

        let data;

        if (savedProfileResultId) {
          try {
            data = await getSession(savedProfileResultId);
          } catch (err) {
            localStorage.removeItem("profileResultId");
            data = await startTest(userId);
            localStorage.setItem("profileResultId", String(data.profileResultId));
          }
        } else {
          data = await startTest(userId);
          localStorage.setItem("profileResultId", String(data.profileResultId));
        }
        if (data.finished) {
          navigate("/result");
          return;
        }

        setSession(data);
      } catch (error) {
        console.error(error);
        setErrorText("Test yüklenirken hata oluştu.");
      } finally {
        setLoading(false);
      }
    }

    initializeTest();
  }, [navigate, userId]);

  async function handleAnswerSubmit() {
    if (!selectedAnswer || !session?.currentQuestion) return;

    setSubmitting(true);
    setErrorText("");

    try {
      const payload = {
        profileResultId: session.profileResultId,
        questionId: session.currentQuestion.qid,
        answerValue: selectedAnswer,
      };

      const data = await submitAnswer(payload);
      setSelectedAnswer(null);

      if (data.finished) {
        setSession(data);
        navigate("/result");
        return;
      }

      setSession(data);
    } catch (error) {
      console.error(error);
      setErrorText("Cevap gönderilirken hata oluştu.");
    } finally {
      setSubmitting(false);
    }
  }

  if (loading) {
    return (
      <div className="page">
        <div className="card">
          <h2>Test yükleniyor...</h2>
        </div>
      </div>
    );
  }

  if (errorText) {
    return (
      <div className="page">
        <div className="card">
          <h2>Hata</h2>
          <p>{errorText}</p>
        </div>
      </div>
    );
  }

  if (!session || !session.currentQuestion) {
    return (
      <div className="page">
        <div className="card">
          <h2>Aktif soru bulunamadı.</h2>
        </div>
      </div>
    );
  }

  const progress = Math.round(
    (session.currentQuestionIndex / session.totalQuestions) * 100
  );

  return (
    <div className="page">
      <div className="card wide-card">
        <div className="test-header">
          <h1>Merhaba {username || "User"}</h1>
          <p>
            Soru {session.currentQuestionIndex + 1} / {session.totalQuestions}
          </p>
        </div>

        <div className="progress-bar-wrapper">
          <div
            className="progress-bar"
            style={{ width: `${progress}%` }}
          ></div>
        </div>

        <div className="question-box">
          <p className="question-id">
            {session.currentQuestion.sid} - {session.currentQuestion.subparameter}
          </p>
          <h2>{session.currentQuestion.questionText}</h2>
        </div>

        <div className="likert-container">
          {likertOptions.map((option) => (
            <button
              key={option.value}
              type="button"
              className={
                selectedAnswer === option.value
                  ? "likert-btn selected"
                  : "likert-btn"
              }
              onClick={() => setSelectedAnswer(option.value)}
            >
              {option.label}
            </button>
          ))}
        </div>

        <div className="likert-labels">
          <span>Kesinlikle Katılmıyorum</span>
          <span>Kesinlikle Katılıyorum</span>
        </div>

        <button
          className="primary-btn"
          onClick={handleAnswerSubmit}
          disabled={!selectedAnswer || submitting}
        >
          {submitting ? "Gönderiliyor..." : "Devam Et"}
        </button>

        {session.scores && session.scores.length > 0 && (
          <div className="score-preview">
            <h3>Anlık Skorlar</h3>
            <div className="score-grid">
              {session.scores.map((score, index) => (
                <div key={index} className="score-item">
                  <strong>{score.traitCode}</strong>
                  <span>{score.traitName}</span>
                  <span>Ort: {score.averageScore.toFixed(2)}</span>
                </div>
              ))}
            </div>
          </div>
        )}
      </div>
      {/*<p>Session ID: {session.profileResultId}</p>*/}
    </div>
  );
}