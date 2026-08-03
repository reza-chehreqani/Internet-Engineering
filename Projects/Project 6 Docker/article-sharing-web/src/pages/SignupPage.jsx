import { Link, useNavigate } from 'react-router-dom';
import { useState } from 'react';
import { toast } from 'react-toastify';
import { signup } from '../api/auth.js';
import { useAuth } from '../context/AuthContext.jsx';
import SignupForm from '../components/SignupForm.jsx';

export default function SignupPage() {
  const navigate = useNavigate();
  const { applyAuth } = useAuth();
  const [saving, setSaving] = useState(false);

  async function handleSubmit(payload) {
    setSaving(true);
    try {
      const auth = await signup(payload);
      applyAuth(auth);
      toast.success('Account created. Welcome!');
      navigate('/');
    } catch (error) {
      toast.error(error.message || 'Could not create account');
    } finally {
      setSaving(false);
    }
  }

  return (
    <section className="auth-layout">
      <SignupForm onSubmit={handleSubmit} saving={saving} />
      <p className="auth-switch">Already have an account? <Link to="/login">Log in</Link></p>
    </section>
  );
}
