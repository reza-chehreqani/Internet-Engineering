import { useState } from 'react';
import { LogIn } from 'lucide-react';

const initialForm = { username: '', password: '' };

export default function LoginForm({ onSubmit, saving }) {
  const [form, setForm] = useState(initialForm);

  function updateField(e) {
    const { name, value } = e.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  }

  function handleSubmit(e) {
    e.preventDefault();
    if (!form.username.trim() || !form.password) return;
    onSubmit({ username: form.username.trim(), password: form.password });
  }

  return (
    <form className="compose-form auth-form" onSubmit={handleSubmit} noValidate>
      <span className="eyebrow">Welcome back</span>
      <h1>Log in</h1>

      <label>
        Username
        <input name="username" value={form.username} onChange={updateField} placeholder="Your username" autoComplete="username" />
      </label>

      <label>
        Password
        <input name="password" type="password" value={form.password} onChange={updateField} placeholder="Your password" autoComplete="current-password" />
      </label>

      <button className="primary-button submit-button" disabled={saving}>
        <LogIn size={18} /> {saving ? 'Logging in...' : 'Log in'}
      </button>
    </form>
  );
}
