const BASE_URL = "https://littleneo-production.up.railway.app";

async function parseJson(response) {
  let data = null;

  try {
    data = await response.json();
  } catch (_) {
    data = null;
  }

  if (!response.ok) {
    const message =
      data?.message ||
      data?.error ||
      data?.details ||
      `HTTP ${response.status} hatası oluştu.`;

    throw new Error(message);
  }

  return data;
}

export async function registerUser(formData) {
  const response = await fetch(`${BASE_URL}/auth/register`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(formData),
  });

  return response.json();
}

export async function loginUser(formData) {
  const response = await fetch(`${BASE_URL}/auth/login`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    credentials: "include",
    body: JSON.stringify(formData),
  });

  return response.json();
}

export async function logoutUser() {
  const response = await fetch(`${BASE_URL}/auth/logout`, {
    method: "POST",
    credentials: "include",
  });

  return response.json();
}

export async function startTest() {
  const response = await fetch(`${BASE_URL}/test/start`, {
    method: "POST",
    credentials: "include",

  });

  return response.json();
}

export async function submitAnswer(payload) {
  const response = await fetch(`${BASE_URL}/test/answer`, {
    method: "POST",
    credentials: "include",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(payload),
  });

  return response.json();
}

export async function getSession(profileResultId) {
  const response = await fetch(`${BASE_URL}/test/session/${profileResultId}`, {
    method: "GET",
    credentials: "include",
  });

  return response.json();
}

export async function getResults() {
  const response = await fetch(`${BASE_URL}/results`, {
    method: "GET",
    credentials: "include",
  });

  return response.json();
}

export async function getResultDetail(profileResultId) {
  const response = await fetch(`${BASE_URL}/results/${profileResultId}`, {
    method: "GET",
    credentials: "include",
  });

  return response.json();
}

export async function getChatResults() {
  const response = await fetch(`${BASE_URL}/chat/results`, {
    method: "GET",
    credentials: "include",
  });

  return response.json();
}

export async function createConversationFromResult(profileResultId) {
  const response = await fetch(
    `${BASE_URL}/chat/conversations/from-result/${profileResultId}`,
    {
      method: "POST",
      credentials: "include",
    }
  );

  return parseJson(response);
}

export async function getConversationMessages(conversationId) {
  const response = await fetch(
    `${BASE_URL}/chat/conversations/${conversationId}/messages`,
    {
      method: "GET",
      credentials: "include",
    }
  );

  return parseJson(response);
}

export async function sendChatMessage(conversationId, content) {
  const response = await fetch(
    `${BASE_URL}/chat/conversations/${conversationId}/messages`,
    {
      method: "POST",
      credentials: "include",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ content }),
    }
  );

  return parseJson(response);
}