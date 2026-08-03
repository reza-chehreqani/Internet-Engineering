import { useState } from 'react';
import { UserPlus } from 'lucide-react';
import { validateEmail, validatePassword, validatePhone } from '../utils/validators.js';

const initialForm = { username: '', password: '', confirmPassword: '', email: '', phoneNumber: '' };

export default function SignupForm({ onSubmit, saving }) {
  const [form, setForm] = useState(initialForm);
  const [errors, setErrors] = useState({});

  function updateField(e) {
    const { name, value } = e.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  }

  function validate() {
    const nextErrors = {};

    if (form.username.trim().length < 3) {
      nextErrors.username = 'Username must be at least 3 characters';
    }

    const passwordError = validatePassword(form.password);
    if (passwordError) nextErrors.password = passwordError;

    if (form.password !== form.confirmPassword) {
      nextErrors.confirmPassword = 'Passwords do not match';
    }

    const emailError = validateEmail(form.email);
    if (emailError) nextErrors.email = emailError;

    const phoneError = validatePhone(form.phoneNumber);
    if (phoneError) nextErrors.phoneNumber = phoneError;

    if (!form.email.trim() && !form.phoneNumber.trim()) {
      nextErrors.email = nextErrors.email || 'Provide an email or a phone number';
      nextErrors.phoneNumber = nextErrors.phoneNumber || 'Provide an email or a phone number';
    }

    setErrors(nextErrors);
    return Object.keys(nextErrors).length === 0;
  }

  function handleSubmit(e) {
    e.preventDefault();
    if (!validate()) return;
    onSubmit({
      username: form.username.trim(),
      password: form.password,
      email: form.email.trim() || undefined,
      phoneNumber: form.phoneNumber.trim() || undefined,
    });
  }

  return (
    <form className="compose-form auth-form" onSubmit={handleSubmit} noValidate>
      <span className="eyebrow">Join the library</span>
      <h1>Create an account</h1>

      <label>
        Username
        <input name="username" value={form.username} onChange={updateField} placeholder="e.g. reza_r" autoComplete="username" />
        {errors.username && <small className="field-error">{errors.username}</small>}
      </label>

      <label>
        Email
        <input name="email" type="email" value={form.email} onChange={updateField} placeholder="you@example.com" autoComplete="email" />
        {errors.email && <small className="field-error">{errors.email}</small>}
      </label>

      <label>
        Phone number
        <input name="phoneNumber" value={form.phoneNumber} onChange={updateField} placeholder="+989123456789" autoComplete="tel" />
        {errors.phoneNumber && <small className="field-error">{errors.phoneNumber}</small>}
      </label>
      <p className="muted compact">Provide at least one of email or phone number.</p>

      <label>
        Password
        <input name="password" type="password" value={form.password} onChange={updateField} placeholder="At least 6 characters, mixed case + a number" autoComplete="new-password" />
        {errors.password && <small className="field-error">{errors.password}</small>}
      </label>

      <label>
        Confirm password
        <input name="confirmPassword" type="password" value={form.confirmPassword} onChange={updateField} autoComplete="new-password" />
        {errors.confirmPassword && <small className="field-error">{errors.confirmPassword}</small>}
      </label>

      <button className="primary-button submit-button" disabled={saving}>
        <UserPlus size={18} /> {saving ? 'Creating account...' : 'Sign up'}
      </button>
    </form>
  );
}
