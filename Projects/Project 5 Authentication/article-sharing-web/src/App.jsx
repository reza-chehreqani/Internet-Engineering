import Header from './components/Header.jsx';
import AppRoutes from './AppRoutes.jsx';

export default function App() {
  return (
    <div className="app-shell">
      <Header />
      <main>
        <AppRoutes />
      </main>
    </div>
  );
}
