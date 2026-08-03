import { useEffect, useState } from 'react';
import { searchArticles } from '../api/articles.js';
import { toast } from 'react-toastify';
import ArticlePicker from './ArticlePicker.jsx';

export default function ReferenceSelectionPanel({ selectedIds, setReferences }) {
  const [candidates, setCandidates] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    let alive = true;
    searchArticles('')
      .then(data => alive && setCandidates(Array.isArray(data) ? data : []))
      .catch(() => toast.warn('Reference list could not be loaded'))
      .finally(() => alive && setLoading(false));
    return () => { alive = false; };
  }, []);

  function toggleReference(id) {
    setReferences((current) => current.includes(id) ? current.filter((item) => item !== id) : [...current, id]);
  }

  return (
    <aside className="reference-panel-create">
      <h2>Select references</h2>
      <p className="muted compact">Optional: choose existing articles that this new article cites.</p>
      <ArticlePicker articles={candidates} selectedIds={selectedIds} onToggle={toggleReference} disabled={loading} />
    </aside>
  );
}