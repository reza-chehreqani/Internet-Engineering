import { useNavigate } from 'react-router-dom';
import { useEffect, useState } from 'react';
import { toast } from 'react-toastify';
import { LogOut } from 'lucide-react';
import { useAuth } from '../context/AuthContext.jsx';
import { changePassword, updateContact } from '../api/auth.js';
import ArticleCard from '../components/ArticleCard.jsx';
import EditContactForm from '../components/EditContactForm.jsx';
import ChangePasswordForm from '../components/ChangePasswordForm.jsx';
import { formatDate } from '../utils/date.js';

export default function ProfilePage() {
  const { user, token, refreshProfile, logout } = useAuth();
  const navigate = useNavigate();
  const [savingContact, setSavingContact] = useState(false);
  const [savingPassword, setSavingPassword] = useState(false);

  useEffect(() => {
    refreshProfile();
  }, [refreshProfile]);

  async function handleContactSubmit(payload) {
    setSavingContact(true);
    try {
      await updateContact(token, payload);
      await refreshProfile();
      toast.success('Contact details updated');
    } catch (error) {
      toast.error(error.message || 'Could not update contact details');
    } finally {
      setSavingContact(false);
    }
  }

  async function handlePasswordSubmit(payload, resetForm) {
    setSavingPassword(true);
    try {
      await changePassword(token, payload);
      toast.success('Password changed');
      resetForm();
    } catch (error) {
      toast.error(error.message || 'Could not change password');
    } finally {
      setSavingPassword(false);
    }
  }

  function handleLogout() {
    logout();
    navigate('/');
  }

  if (!user) return null;

  return (
    <section className="profile-layout">
      <div className="profile-header">
        <div>
          <span className="eyebrow">Your profile</span>
          <h1>{user.username}</h1>
          <p className="muted">Member since {formatDate(user.createdAt)}</p>
        </div>
        <button type="button" className="ghost-button" onClick={handleLogout}>
          <LogOut size={16} /> Log out
        </button>
      </div>

      <div className="profile-grid">
        <EditContactForm user={user} onSubmit={handleContactSubmit} saving={savingContact} />
        <ChangePasswordForm onSubmit={handlePasswordSubmit} saving={savingPassword} />
      </div>

      <section>
        <h2>Your published articles</h2>
        {user.articles?.length ? (
          <div className="article-grid">
            {user.articles.map((article) => <ArticleCard key={article.id} article={article} />)}
          </div>
        ) : (
          <p className="muted">You haven't published any articles yet.</p>
        )}
      </section>
    </section>
  );
}
