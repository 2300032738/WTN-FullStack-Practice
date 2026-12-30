import { createContext, useContext, useState } from 'react';
import { BrowserRouter, Link, Navigate, Route, Routes } from 'react-router-dom';

const Auth = createContext(null);

function AuthProvider({ children }) {
  const [user, setUser] = useState(null);
  return <Auth.Provider value={{ user, login: () => setUser('student'), logout: () => setUser(null) }}>{children}</Auth.Provider>;
}

function Protected({ children }) {
  return useContext(Auth).user ? children : <Navigate to="/" replace />;
}

function Home() {
  const { user, login, logout } = useContext(Auth);
  return <><h2>Home</h2><button onClick={user ? logout : login}>{user ? 'Log out' : 'Log in'}</button></>;
}

export default function App() {
  return (
    <AuthProvider>
      <BrowserRouter>
        <nav><Link to="/">Home</Link> | <Link to="/student">Student</Link> | <Link to="/courses">Courses</Link> | <Link to="/about">About</Link></nav>
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/student" element={<Protected><h2>Student Dashboard</h2></Protected>} />
          <Route path="/courses" element={<h2>Courses</h2>} />
          <Route path="/about" element={<h2>About</h2>} />
        </Routes>
      </BrowserRouter>
    </AuthProvider>
  );
}
