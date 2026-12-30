import { BrowserRouter, Link, Outlet, Route, Routes, useNavigate, useParams } from 'react-router-dom';
import { students } from './students';

function Students() {
  return (
    <>
      {students.map(s => <p key={s.id}><Link to={`${s.id}`}>{s.name}</Link></p>)}
      <Outlet />
    </>
  );
}

function Details() {
  const { id } = useParams();
  const navigate = useNavigate();
  const s = students.find(x => x.id === Number(id));
  if (!s) return <p>Student not found</p>;
  return <><p>{s.name}, {s.department}, {s.marks}</p><button onClick={() => navigate('/students')}>Back</button></>;
}

export default function App() {
  return (
    <BrowserRouter>
      <Link to="/students">Students</Link>
      <Routes>
        <Route path="/" element={<h2>Home</h2>} />
        <Route path="/students" element={<Students />}>
          <Route path=":id" element={<Details />} />
        </Route>
      </Routes>
    </BrowserRouter>
  );
}
