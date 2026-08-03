import { Save } from 'lucide-react';

export default function ArticleForm({ form, setForm, onSubmit, saving }) {
  function updateField(e) {
    const { name, value } = e.target;
    setForm(prev => ({ ...prev, [name]: value }));
  }

  return (
    <form className="compose-form" onSubmit={onSubmit}>
      <span className="eyebrow">New submission</span>
      <h1>Write an article</h1>

      <label>
        Title
        <input name="title" value={form.title} onChange={updateField} placeholder="The main headline for the article..." />
      </label>

      <label>
        Abstract
        <textarea name="abstractText" value={form.abstractText} onChange={updateField} rows="4" placeholder="A short summary of the article..." />
      </label>

      <label>
        Body
        <textarea name="content" value={form.content} onChange={updateField} rows="12" placeholder="Write the full article body here..." />
      </label>

      <button className="primary-button submit-button" disabled={saving}>
        <Save size={18} /> {saving ? 'Publishing...' : 'Publish article'}
      </button>
    </form>
  );
}