import { NavLink, useNavigate } from 'react-router-dom';
import { BookOpenText, Feather, LogIn, LogOut, PlusCircle, UserCircle, UserPlus } from 'lucide-react';
import { useAuth } from '../context/AuthContext.jsx';

export default function Header() {
  const { isAuthenticated, user, logout } = useAuth();
  const navigate = useNavigate();

  function handleLogout() {
    logout();
    navigate('/');
  }

  return (
    <header className="topbar">
      <NavLink to="/" className="brand" aria-label="Go to home page">
        <span className="brand-mark"><Feather size={22} /></span>
        <span>
          <strong>Article Harbor</strong>
          <small>share, cite, discover</small>
        </span>
      </NavLink>
      <nav className="nav-links">
        <NavLink to="/" end><BookOpenText size={18} /> Library</NavLink>
        {isAuthenticated ? (
          <>
            <NavLink to="/new"><PlusCircle size={18} /> New article</NavLink>
            <NavLink to="/profile"><UserCircle size={18} /> {user?.username}</NavLink>
            <button type="button" className="nav-button" onClick={handleLogout}>
              <LogOut size={18} /> Logout
            </button>
          </>
        ) : (
          <>
            <NavLink to="/login"><LogIn size={18} /> Login</NavLink>
            <NavLink to="/signup"><UserPlus size={18} /> Sign up</NavLink>
          </>
        )}
      </nav>
    </header>
  );
}
