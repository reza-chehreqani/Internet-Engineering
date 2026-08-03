import { Link, useParams } from 'react-router-dom';
import { ArrowLeft } from 'lucide-react';
import useArticle from '../hooks/useArticle.js';
import ArticleSkeleton from '../components/ArticleSkeleton.jsx';
import ArticleEmptyState from '../components/ArticleEmptyState.jsx';
import ArticleDetail from '../components/ArticleDetail.jsx';
import ReferencesPanel from '../components/ReferencesPanel.jsx';

export default function ArticlePage() {
  const { id } = useParams();
  const { article, loading } = useArticle(id);

  if (loading) return <ArticleSkeleton />;
  if (!article) return <ArticleEmptyState />;

  return (
    <article className="article-detail">
      <Link to="/" className="back-link"><ArrowLeft size={17} /> Back to library</Link>
      <ArticleDetail article={article} />
      <ReferencesPanel references={article.references || []} />
    </article>
  );
}
