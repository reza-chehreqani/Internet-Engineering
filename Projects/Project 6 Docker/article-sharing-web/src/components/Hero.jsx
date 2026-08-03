import { SlidersHorizontal } from 'lucide-react';

export default function Hero({ articleCount }) {
  return (
    <section className="hero">
      <div>
        <span className="eyebrow">Computer Assignment 4 · React</span>
        <h1>A small reading room for technical articles.</h1>
        <p>Search published articles, open details, and create new entries.</p>
      </div>
      <div className="hero-card">
        <SlidersHorizontal size={22} />
        <strong>{articleCount}</strong>
        <span>visible articles</span>
      </div>
    </section>
  );
}