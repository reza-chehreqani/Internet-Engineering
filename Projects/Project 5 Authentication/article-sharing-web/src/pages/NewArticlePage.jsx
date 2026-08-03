import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { toast } from 'react-toastify';
import { createArticle } from '../api/articles.js';
import { useAuth } from '../context/AuthContext.jsx';
import ArticleForm from '../components/ArticleForm.jsx';
import ReferenceSelectionPanel from '../components/ReferenceSelectionPanel.jsx';

const initialForm = { title: '', abstractText: '', content: '' };

export default function NewArticlePage() {
  const navigate = useNavigate();
  const { token } = useAuth();
  const [form, setForm] = useState(initialForm);
  const [references, setReferences] = useState([]);
  const [saving, setSaving] = useState(false);

  async function handleSubmit(event) {
    event.preventDefault();
    if (!form.title.trim() || !form.abstractText.trim() || !form.content.trim()) {
      toast.error('Title, abstract, and body are required.');
      return;
    }

    setSaving(true);
    try {
      const created = await createArticle(
        {
          title: form.title.trim(),
          abstractText: form.abstractText.trim(),
          content: form.content.trim(),
          referenceIds: references,
        },
        token
      );
      toast.success('Article published successfully.');
      navigate(`/articles/${created.id}`);
    } catch (error) {
      toast.error(error.message || 'Could not create article');
    } finally {
      setSaving(false);
    }
  }

  return (
    <section className="compose-layout">
      <ArticleForm form={form} setForm={setForm} onSubmit={handleSubmit} saving={saving} />
      <ReferenceSelectionPanel selectedIds={references} setReferences={setReferences} />
    </section>
  );
}
