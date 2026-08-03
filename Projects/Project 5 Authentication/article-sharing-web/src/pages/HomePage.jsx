import useArticleSearch from '../hooks/useArticleSearch.js';
import Hero from '../components/Hero.jsx';
import SearchBar from '../components/SearchBar.jsx';
import ArticleCard from '../components/ArticleCard.jsx';
import EmptyState from '../components/EmptyState.jsx';

export default function HomePage() {
  const { query, setQuery, articles, loading } = useArticleSearch();

  return (
    <>
      <Hero articleCount={articles.length} />
      <SearchBar query={query} onQueryChange={setQuery} onClear={() => setQuery('')} />

      {loading ? (
        <div className="skeleton-list">
          <div /><div /><div />
        </div>
      ) : articles.length ? (
        <section className="article-grid">
          {articles.map((article) => <ArticleCard key={article.id} article={article} />)}
        </section>
      ) : (
        <EmptyState searchTerm={query} />
      )}
    </>
  );
}
