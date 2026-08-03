import { useState } from 'react';
import { KeyRound } from 'lucide-react';
import { validatePassword } from '../utils/validators.js';

const initialForm = { currentPassword: '', newPassword: '', confirmPassword: '' };

export default function ChangePasswordForm({ onSubmit, saving }) {
  const [form, setForm] = useState(initialForm);
  const [errors, setErrors] = useState({});

  function updateField(e) {
    const { name, value } = e.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  }

  function handleSubmit(e) {
    e.preventDefault();
    const nextErrors = {};

    if (!form.currentPassword) nextErrors.currentPassword = 'Current password is required';

    const passwordError = validatePassword(form.newPassword);
    if (passwordError) nextErrors.newPassword = passwordError;

    if (form.newPassword !== form.confirmPassword) {
      nextErrors.confirmPassword = 'Passwords do not match';
    }

    setErrors(nextErrors);
    if (Object.keys(nextErrors).length) return;

    onSubmit({ currentPassword: form.currentPassword, newPassword: form.newPassword }, () => setForm(initialForm));
  }

  return (
    <form className="compose-form profile-card" onSubmit={handleSubmit} noValidate>
      <h2>Change password</h2>
      <label>
        Current password
        <input name="currentPassword" type="password" value={form.currentPassword} onChange={updateField} autoComplete="current-password" />
        {errors.currentPassword && <small className="field-error">{errors.currentPassword}</small>}
      </label>
      <label>
        New password
        <input name="newPassword" type="password" value={form.newPassword} onChange={updateField} autoComplete="new-password" />
        {errors.newPassword && <small className="field-error">{errors.newPassword}</small>}
      </label>
      <label>
        Confirm new password
        <input name="confirmPassword" type="password" value={form.confirmPassword} onChange={updateField} autoComplete="new-password" />
        {errors.confirmPassword && <small className="field-error">{errors.confirmPassword}</small>}
      </label>
      <button className="primary-button submit-button" disabled={saving}>
        <KeyRound size={18} /> {saving ? 'Updating...' : 'Update password'}
      </button>
    </form>
  );
}
