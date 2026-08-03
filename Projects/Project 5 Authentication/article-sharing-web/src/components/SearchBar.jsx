import { Search } from 'lucide-react';

export default function SearchBar({ query, onQueryChange, onClear }) {
  return (
    <section className="toolbar">
      <Search size={19} />
      <input
        value={query}
        onChange={(e) => onQueryChange(e.target.value)}
        placeholder="Search by title or abstract..."
        aria-label="Search articles"
      />
      {query && <button onClick={onClear} className="ghost-button">Clear</button>}
    </section>
  );
}