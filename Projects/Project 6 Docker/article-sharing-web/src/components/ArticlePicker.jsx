import { Check, Search } from 'lucide-react';

export default function ArticlePicker({ articles, selectedIds, onToggle, disabled }) {
  if (disabled) {
    return <p className="muted compact">Loading existing articles for reference selection...</p>;
  }

  if (!articles.length) {
    return <p className="empty-mini"><Search size={18} /> No existing article is available to reference.</p>;
  }

  return (
    <div className="reference-grid">
      {articles.map((article) => {
        const active = selectedIds.includes(article.id);
        return (
          <button
            type="button"
            key={article.id}
            className={`reference-choice ${active ? 'selected' : ''}`}
            onClick={() => onToggle(article.id)}
          >
            <span className="choice-check">{active && <Check size={16} />}</span>
            <span className="choice-title">{article.title}</span>
            <span className="choice-abstract">{article.abstractText}</span>
          </button>
        );
      })}
    </div>
  );
}
