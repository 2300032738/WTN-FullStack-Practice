import { useEffect, useState } from 'react';
import { api, run, fields, openFile } from './api';

export default function Course({ course, user }) {
  const id = course.id, student = user.role === 'STUDENT', teacher = user.role === 'INSTRUCTOR';
  const [files, setFiles] = useState([]);
  const [tasks, setTasks] = useState([]);
  const [reviews, setReviews] = useState([]);
  const [mine, setMine] = useState(null);
  const [subs, setSubs] = useState([]);

  const load = run(async () => {
    setFiles(await api('/content/course/' + id));
    setTasks(await api('/assessments/course/' + id));
    setReviews(await api(`/courses/${id}/reviews`));
    if (student) setMine((await api('/enrollments')).find(e => e.courseId === id));
  });
  useEffect(() => { load(); }, [id]);
  const post = (path, body) => run(async () => { await api(path, { method: 'POST', body }); load(); })();

  return (
    <>
      <h1>{course.title}</h1>
      {student && (mine ? <p>Progress: {mine.progress}% <progress value={mine.progress} max="100" /></p>
        : <button onClick={() => post('/enrollments/' + id)}>Enroll</button>)}

      <section><h3>Materials</h3>
        {files.map(f => <p key={f.id}>{f.name}
          <button onClick={run(() => openFile('/content/file/' + f.id))}>View</button>
          {mine && <button onClick={() => post(`/enrollments/${id}/complete/${f.id}`)}>Mark done</button>}</p>)}
        {teacher && <form onSubmit={e => { e.preventDefault(); post('/content/course/' + id, new FormData(e.target)); }}>
          <input type="file" name="file" required /><button>Upload</button></form>}
      </section>

      <section><h3>Assignments and quizzes</h3>
        {tasks.map(t => <div key={t.id}><p>{t.type}: {t.question}</p>
          {mine && <form onSubmit={run(async e => { const s = await api(`/assessments/${t.id}/submit`, { method: 'POST', body: fields(e) });
              alert(s.score == null ? 'Submitted for grading' : 'Score: ' + s.score); })}>
            <input name="answer" placeholder="Your answer" required /><button>Submit answer</button></form>}
          {teacher && <button onClick={run(async () => setSubs(await api(`/assessments/${t.id}/submissions`)))}>See submissions</button>}
        </div>)}
        {subs.map(s => <p key={s.id}>Student {s.studentId}: {s.answer} ({s.score ?? 'ungraded'})
          <button onClick={run(async () => { const n = prompt('Score 0 to 100'); if (n) { await api(`/assessments/submissions/${s.id}/grade/${n}`, { method: 'PUT' }); setSubs([]); } })}>Grade</button></p>)}
        {teacher && <form onSubmit={e => post('/assessments', { ...fields(e), courseId: id })}>
          <select name="type"><option>ASSIGNMENT</option><option>QUIZ</option></select>
          <input name="question" placeholder="Question" required /><input name="correctAnswer" placeholder="Quiz answer" /><button>Add</button></form>}
      </section>

      {mine && <button onClick={run(async () => {
        const c = await api('/certificates/' + id, { method: 'POST', body: { name: user.name, title: course.title } });
        await openFile(`/certificates/${c.code}/pdf`); })}>Get certificate</button>}

      <section><h3>Ratings and feedback</h3>
        {reviews.map(r => <p key={r.id}>{r.rating}/5 {r.comment}</p>)}
        {student && <form onSubmit={e => post(`/courses/${id}/reviews`, fields(e))}>
          <input name="rating" type="number" min="1" max="5" required /><input name="comment" placeholder="Comment" /><button>Send feedback</button></form>}
      </section>
    </>
  );
}
