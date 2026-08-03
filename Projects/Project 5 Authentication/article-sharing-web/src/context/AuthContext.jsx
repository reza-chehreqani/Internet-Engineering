import { createContext, useCallback, useContext, useEffect, useMemo, useState } from 'react';
import { getProfile } from '../api/auth.js';

const AuthContext = createContext(null);
const TOKEN_KEY = 'articleHarborToken';

export function AuthProvider({ children }) {
  const [token, setToken] = useState(() => localStorage.getItem(TOKEN_KEY));
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);

  const loadProfile = useCallback(async (activeToken) => {
    if (!activeToken) {
      setUser(null);
      setLoading(false);
      return;
    }
    try {
      const profile = await getProfile(activeToken);
      setUser(profile);
    } catch {
      setUser(null);
      setToken(null);
      localStorage.removeItem(TOKEN_KEY);
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    setLoading(true);
    loadProfile(token);
  }, [token, loadProfile]);

  const applyAuth = useCallback((authResponse) => {
    localStorage.setItem(TOKEN_KEY, authResponse.token);
    setUser(authResponse.user);
    setToken(authResponse.token);
  }, []);

  const logout = useCallback(() => {
    localStorage.removeItem(TOKEN_KEY);
    setToken(null);
    setUser(null);
  }, []);

  const refreshProfile = useCallback(() => loadProfile(token), [loadProfile, token]);

  const value = useMemo(
    () => ({ token, user, loading, isAuthenticated: !!user, applyAuth, logout, refreshProfile }),
    [token, user, loading, applyAuth, logout, refreshProfile]
  );

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (!context) throw new Error('useAuth must be used within an AuthProvider');
  return context;
}
