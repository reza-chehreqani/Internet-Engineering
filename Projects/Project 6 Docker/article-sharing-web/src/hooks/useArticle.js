import { useEffect, useState } from 'react';
import { toast } from 'react-toastify';
import { getArticle } from '../api/articles';

export default function useArticle(id) {
  const [article, setArticle] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    let alive = true;
    async function load() {
      setLoading(true);
      try {
        const data = await getArticle(id);
        if (alive) setArticle(data);
      } catch (error) {
        toast.error(error.message || 'Article was not found');
      } finally {
        if (alive) setLoading(false);
      }
    }
    load();
    return () => { alive = false; };
  }, [id]);

  return { article, loading };
}