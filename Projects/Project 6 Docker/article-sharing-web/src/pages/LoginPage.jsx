import { Link, useLocation, useNavigate } from 'react-router-dom';
import { useState } from 'react';
import { toast } from 'react-toastify';
import { login } from '../api/auth.js';
import { useAuth } from '../context/AuthContext.jsx';
import LoginForm from '../components/LoginForm.jsx';

export default function LoginPage() {
  const navigate = useNavigate();
  const location = useLocation();
  const { applyAuth } = useAuth();
  const [saving, setSaving] = useState(false);

  async function handleSubmit(payload) {
    setSaving(true);
    try {
      const auth = await login(payload);
      applyAuth(auth);
      toast.success(`Welcome back, ${auth.user.username}!`);
      navigate(location.state?.from?.pathname || '/');
    } catch (error) {
      toast.error(error.message || 'Login failed');
    } finally {
      setSaving(false);
    }
  }

  return (
    <section className="auth-layout">
      <LoginForm onSubmit={handleSubmit} saving={saving} />
      <p className="auth-switch">New here? <Link to="/signup">Create an account</Link></p>
    </section>
  );
}
