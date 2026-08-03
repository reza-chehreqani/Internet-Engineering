import { ScrollText } from 'lucide-react';
import { formatDate } from '../utils/date';

export default function ArticleDetail({ article }) {
  const paragraphs = article.content.split('\n').filter(Boolean);

  return (
    <div className="paper">
      <div className="paper-meta">
        <ScrollText size={18} />
        Published {formatDate(article.publishedAt)}
        {article.authorUsername && <> · by {article.authorUsername}</>}
      </div>
      <h1>{article.title}</h1>
      <section className="abstract-box">
        <h2>Abstract</h2>
        <p>{article.abstractText}</p>
      </section>
      <section className="content-box">
        <h2>Content</h2>
        {paragraphs.map((paragraph, index) => (
          <p key={index}>{paragraph}</p>
        ))}
      </section>
    </div>
  );
}