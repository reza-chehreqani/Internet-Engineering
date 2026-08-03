import { Link } from 'react-router-dom';

export default function ArticleEmptyState({ message = 'Article not found' }) {
  return (
    <section className="empty-state">
      <h2>{message}</h2>
      <Link className="primary-button" to="/">Back to library</Link>
    </section>
  );
}