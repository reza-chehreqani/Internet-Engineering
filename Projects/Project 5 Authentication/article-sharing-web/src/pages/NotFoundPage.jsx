import { Link } from 'react-router-dom';

export default function NotFoundPage() {
  return (
    <section className="empty-state">
      <h1>404</h1>
      <h2>This route does not exist.</h2>
      <Link className="primary-button" to="/">Return home</Link>
    </section>
  );
}
