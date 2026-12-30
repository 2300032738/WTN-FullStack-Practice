import { useRef, useState } from 'react';

const empty = { name: '', roll: '', email: '', department: '', gender: '' };

function validate(v) {
  if (Object.values(v).some(x => !x.trim())) return 'All fields are required';
  if (!/^\S+@\S+\.\S+$/.test(v.email)) return 'Enter a valid email';
  if (!/^[A-Z0-9]{5,12}$/.test(v.roll)) return 'Roll number: 5-12 capital letters or digits';
  return '';
}

function RegistrationForm({ onSubmit }) {
  const [form, setForm] = useState(empty);
  const [error, setError] = useState('');
  const change = e => setForm({ ...form, [e.target.name]: e.target.value });

  function submit(e) {
    e.preventDefault();
    const message = validate(form);
    setError(message);
    if (!message) { onSubmit(form); setForm(empty); }
  }

  return (
    <form onSubmit={submit} noValidate>
      {[['name', 'Student Name'], ['roll', 'Roll Number'], ['email', 'Email'], ['department', 'Department']].map(([key, label]) => (
        <p key={key}><label>{label} <input name={key} value={form[key]} onChange={change} /></label></p>
      ))}
      <p><label>Gender <select name="gender" value={form.gender} onChange={change}>
        <option value="">Select</option><option>Female</option><option>Male</option><option>Other</option>
      </select></label></p>
      <p role="alert">{error}</p>
      <button>Register</button>
    </form>
  );
}

function UncontrolledForm() {
  const name = useRef(null);
  return (
    <form onSubmit={e => { e.preventDefault(); alert(name.current.value); }}>
      <input ref={name} placeholder="Name (uncontrolled)" required />
      <button>Show</button>
    </form>
  );
}

export default function App() {
  const [saved, setSaved] = useState(null);
  return (
    <>
      <RegistrationForm onSubmit={setSaved} />
      {saved && <pre>{JSON.stringify(saved, null, 2)}</pre>}
      <UncontrolledForm />
    </>
  );
}
