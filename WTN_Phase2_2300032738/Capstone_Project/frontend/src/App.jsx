import { useEffect, useState } from 'react';
import { api, run, fields } from './api';
import Course from './Course';

export default function App() {
  const [user, setUser] = useState(null);
  const [courses, setCourses] = useState([]);
  const [open, setOpen] = useState(null);
  const load = run(async () => setCourses(await api('/courses')));
  useEffect(() => { if (user) load(); }, [user]);

  const auth = run(async e => {
    const mode = e.nativeEvent.submitter.value;
    const u = await api('/auth/' + mode, { method: 'POST', body: fields(e) });
    sessionStorage.setItem('token', u.token);
    setUser(u);
  });

  if (!user) return (
    <form onSubmit={auth}>
      <h1>Sign in to your courses</h1>
      <input name="name" placeholder="Name (to register)" />
      <input name="email" type="email" placeholder="Email" required />
      <input name="password" type="password" placeholder="Password" required />
      <select name="role"><option value="STUDENT">Student</option><option value="INSTRUCTOR">Instructor</option></select>
      <button value="login">Log in</button><button value="register">Register</button>
    </form>
  );

  return (
    <>
      <header><h2>{user.name}</h2><button onClick={() => { sessionStorage.clear(); setUser(null); setOpen(null); }}>Log out</button></header>
      {open ? <><button onClick={() => setOpen(null)}>All courses</button><Course course={open} user={user} /></> : <>
        {user.role === 'INSTRUCTOR' && <form onSubmit={run(async e => { await api('/courses', { method: 'POST', body: fields(e) }); load(); })}>
          <input name="title" placeholder="Course title" required /><input name="description" placeholder="Description" /><button>Create course</button>
        </form>}
        {courses.map(c => <section key={c.id}><h3>{c.title}</h3><p>{c.description}</p>
          <button onClick={() => setOpen(c)}>Open</button>
          {user.role === 'ADMIN' && <button onClick={run(async () => { await api('/courses/' + c.id, { method: 'DELETE' }); load(); })}>Delete</button>}
        </section>)}
      </>}
    </>
  );
}
