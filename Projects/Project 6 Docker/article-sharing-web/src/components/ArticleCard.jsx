import { Link } from 'react-router-dom';
import { ArrowUpRight, Link2 } from 'lucide-react';
import { formatDate } from '../utils/date.js';

export default function ArticleCard({ article }) {
  return (
    <article className="article-card">
      <div className="card-date">
        {formatDate(article.publishedAt)}
        {article.authorUsername && <span> · {article.authorUsername}</span>}
      </div>
      <h2>{article.title}</h2>
      <p>{article.abstractText}</p>
      <div className="card-footer">
        <span className="ref-pill"><Link2 size={15} /> {article.citationCount ?? 0} cites</span>
        <Link className="read-link" to={`/articles/${article.id}`}>Read <ArrowUpRight size={16} /></Link>
      </div>
    </article>
  );
}
