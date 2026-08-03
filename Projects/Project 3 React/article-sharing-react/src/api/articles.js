const API_BASE = import.meta.env.VITE_API_BASE_URL || '';

async function readResponse(response) {
  const text = await response.text();
  let data = null;
  try {
    data = text ? JSON.parse(text) : null;
  } catch {
    data = text;
  }

  if (!response.ok) {
    const message =
      data?.message ||
      data?.error ||
      (typeof data === 'string' && data) ||
      `Request failed with status ${response.status}`;
    throw new Error(message);
  }
  return data;
}

export async function searchArticles(query = '') {
  const params = new URLSearchParams();
  if (query.trim()) params.set('q', query.trim());
  const url = `${API_BASE}/api/articles${params.toString() ? `?${params}` : ''}`;
  const response = await fetch(url);
  return readResponse(response);
}

export async function getArticle(id) {
  const response = await fetch(`${API_BASE}/api/articles/${encodeURIComponent(id)}`);
  return readResponse(response);
}

export async function createArticle(payload) {
  const response = await fetch(`${API_BASE}/api/articles`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload),
  });
  return readResponse(response);
}
