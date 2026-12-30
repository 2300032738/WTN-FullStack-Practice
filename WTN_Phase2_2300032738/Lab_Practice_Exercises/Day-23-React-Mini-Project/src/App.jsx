import { useEffect, useState } from 'react';

const blank = { studentName: '', email: '', marks: '', departmentId: '1' };

async function api(path = '', options) {
  const res = await fetch('/api/students' + path, { headers: { 'Content-Type': 'application/json' }, ...options });
  if (!res.ok) {
    const body = await res.json().catch(() => null);
    throw new Error(body ? Object.values(body).join(', ') : `Request failed (${res.status})`);
  }
  return res.status === 204 ? null : res.json();
}

export default function App() {
  const [students, setStudents] = useState([]);
  const [form, setForm] = useState(blank);
  const [editing, setEditing] = useState(null);
  const [query, setQuery] = useState('');
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  async function run(action) {
    setLoading(true);
    setError('');
    try {
      if (action) await action();
      setStudents(await api());
    } catch (e) {
      setError(e.message);
    } finally {
      setLoading(false);
    }
  }
  useEffect(() => { run(); }, []);

  const change = e => setForm({ ...form, [e.target.name]: e.target.value });

  function save(e) {
    e.preventDefault();
    const { departmentId, ...rest } = form;
    const body = JSON.stringify({ ...editing, ...rest, marks: Number(form.marks), department: { departmentId: Number(departmentId) } });
    run(async () => {
      await api(editing ? `/${editing.studentId}` : '', { method: editing ? 'PUT' : 'POST', body });
      setForm(blank);
      setEditing(null);
    });
  }

  function edit(s) {
    setEditing(s);
    setForm({ studentName: s.studentName, email: s.email, marks: s.marks, departmentId: String(s.department?.departmentId ?? 1) });
  }

  const shown = students.filter(s => s.studentName.toLowerCase().includes(query.toLowerCase()));

  return (
    <>
      <h1>Students</h1>
      <form onSubmit={save}>
        <input name="studentName" placeholder="Name" value={form.studentName} onChange={change} required />
        <input name="email" type="email" placeholder="Email" value={form.email} onChange={change} required />
        <input name="marks" type="number" min="0" max="100" placeholder="Marks" value={form.marks} onChange={change} required />
        <select name="departmentId" value={form.departmentId} onChange={change}>
          <option value="1">CSE</option><option value="2">ECE</option>
        </select>
        <button disabled={loading}>{editing ? 'Update' : 'Register'}</button>
        {editing && <button type="button" onClick={() => { setEditing(null); setForm(blank); }}>Cancel</button>}
      </form>
      <input placeholder="Search by name" value={query} onChange={e => setQuery(e.target.value)} />
      {loading && <p>Loading...</p>}
      {error && <p role="alert">{error}</p>}
      <table>
        <thead><tr><th>Name</th><th>Department</th><th>Email</th><th>Marks</th><th>Actions</th></tr></thead>
        <tbody>
          {shown.map(s => (
            <tr key={s.studentId}>
              <td>{s.studentName}</td><td>{s.department?.name}</td><td>{s.email}</td><td>{s.marks}</td>
              <td>
                <button onClick={() => edit(s)}>Edit</button>
                <button onClick={() => window.confirm('Delete?') && run(() => api(`/${s.studentId}`, { method: 'DELETE' }))}>Delete</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </>
  );
}
