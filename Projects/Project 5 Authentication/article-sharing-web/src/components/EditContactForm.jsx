import { useState } from 'react';
import { Save } from 'lucide-react';
import { validateEmail, validatePhone } from '../utils/validators.js';

export default function EditContactForm({ user, onSubmit, saving }) {
  const [email, setEmail] = useState(user.email || '');
  const [phoneNumber, setPhoneNumber] = useState(user.phoneNumber || '');
  const [errors, setErrors] = useState({});

  function handleSubmit(e) {
    e.preventDefault();
    const nextErrors = {};

    const emailError = validateEmail(email);
    if (emailError) nextErrors.email = emailError;

    const phoneError = validatePhone(phoneNumber);
    if (phoneError) nextErrors.phoneNumber = phoneError;

    if (!email.trim() && !phoneNumber.trim()) {
      nextErrors.email = nextErrors.email || 'Provide an email or a phone number';
      nextErrors.phoneNumber = nextErrors.phoneNumber || 'Provide an email or a phone number';
    }

    setErrors(nextErrors);
    if (Object.keys(nextErrors).length) return;

    onSubmit({ email: email.trim() || undefined, phoneNumber: phoneNumber.trim() || undefined });
  }

  return (
    <form className="compose-form profile-card" onSubmit={handleSubmit} noValidate>
      <h2>Contact details</h2>
      <label>
        Email
        <input value={email} onChange={(e) => setEmail(e.target.value)} placeholder="you@example.com" autoComplete="email" />
        {errors.email && <small className="field-error">{errors.email}</small>}
      </label>
      <label>
        Phone number
        <input value={phoneNumber} onChange={(e) => setPhoneNumber(e.target.value)} placeholder="+989123456789" autoComplete="tel" />
        {errors.phoneNumber && <small className="field-error">{errors.phoneNumber}</small>}
      </label>
      <button className="primary-button submit-button" disabled={saving}>
        <Save size={18} /> {saving ? 'Saving...' : 'Save changes'}
      </button>
    </form>
  );
}
