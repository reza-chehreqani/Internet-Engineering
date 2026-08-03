import { API_BASE, authHeaders, readResponse } from './client.js';

export async function signup(payload) {
  const response = await fetch(`${API_BASE}/api/auth/signup`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload),
  });
  return readResponse(response);
}

export async function login(payload) {
  const response = await fetch(`${API_BASE}/api/auth/login`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload),
  });
  return readResponse(response);
}

export async function getProfile(token) {
  const response = await fetch(`${API_BASE}/api/users/me`, {
    headers: authHeaders(token),
  });
  return readResponse(response);
}

export async function updateContact(token, payload) {
  const response = await fetch(`${API_BASE}/api/users/me/contact`, {
    method: 'PATCH',
    headers: { 'Content-Type': 'application/json', ...authHeaders(token) },
    body: JSON.stringify(payload),
  });
  return readResponse(response);
}

export async function changePassword(token, payload) {
  const response = await fetch(`${API_BASE}/api/users/me/password`, {
    method: 'PATCH',
    headers: { 'Content-Type': 'application/json', ...authHeaders(token) },
    body: JSON.stringify(payload),
  });
  return readResponse(response);
}
