import { Route, Routes } from 'react-router-dom';
import HomePage from './pages/HomePage.jsx';
import ArticlePage from './pages/ArticlePage.jsx';
import NewArticlePage from './pages/NewArticlePage.jsx';
import NotFoundPage from './pages/NotFoundPage.jsx';

export default function AppRoutes() {
  return (
    <Routes>
      <Route path="/" element={<HomePage />} />
      <Route path="/articles/:id" element={<ArticlePage />} />
      <Route path="/new" element={<NewArticlePage />} />
      <Route path="*" element={<NotFoundPage />} />
    </Routes>
  );
}