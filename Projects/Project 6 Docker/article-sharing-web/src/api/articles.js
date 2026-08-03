import { API_BASE, authHeaders, readResponse } from './client.js';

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

export async function createArticle(payload, token) {
  const response = await fetch(`${API_BASE}/api/articles`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json', ...authHeaders(token) },
    body: JSON.stringify(payload),
  });
  return readResponse(response);
}
