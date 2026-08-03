import { Link } from 'react-router-dom';
import { Link2 } from 'lucide-react';

export default function ReferencesPanel({ references }) {
  return (
    <aside className="references-panel">
      <h2><Link2 size={19} /> References</h2>
      {references.length ? (
        references.map((ref) => (
          <Link className="reference-row" key={ref.id} to={`/articles/${ref.id}`}>
            <strong>{ref.title}</strong>
            <span>{ref.abstractText}</span>
          </Link>
        ))
      ) : (
        <p className="muted">This article does not reference another article.</p>
      )}
    </aside>
  );
}