import { useEffect, useState } from 'react';
import { toast } from 'react-toastify';
import { searchArticles } from '../api/articles.js';

export default function useArticleSearch(initialQuery = '') {
  const [query, setQuery] = useState(initialQuery);
  const [articles, setArticles] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const controller = new AbortController();
    const timer = setTimeout(async () => {
      setLoading(true);
      try {
        const list = await searchArticles(query);
        if (!controller.signal.aborted) setArticles(Array.isArray(list) ? list : []);
      } catch (error) {
        if (!controller.signal.aborted) toast.error(error.message || 'Could not load articles');
      } finally {
        if (!controller.signal.aborted) setLoading(false);
      }
    }, 280);

    return () => {
      controller.abort();
      clearTimeout(timer);
    };
  }, [query]);

  return { query, setQuery, articles, loading };
}