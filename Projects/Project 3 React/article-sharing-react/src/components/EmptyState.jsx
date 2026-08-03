import { LibraryBig } from 'lucide-react';
import { Link } from 'react-router-dom';

export default function EmptyState({ searchTerm }) {
  return (
    <section className="empty-state">
      <LibraryBig size={42} />
      <h2>{searchTerm ? 'Nothing matched your search' : 'The library is still quiet'}</h2>
      <p>{searchTerm ? 'Try another keyword or clear the search field.' : 'Publish the first article and start building the reference network.'}</p>
      {!searchTerm && <Link className="primary-button" to="/new">Create article</Link>}
    </section>
  );
}
