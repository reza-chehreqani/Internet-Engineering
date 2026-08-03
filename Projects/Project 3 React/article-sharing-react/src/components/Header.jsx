import { NavLink } from 'react-router-dom';
import { BookOpenText, Feather, PlusCircle } from 'lucide-react';

export default function Header() {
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
        <NavLink to="/new"><PlusCircle size={18} /> New article</NavLink>
      </nav>
    </header>
  );
}
