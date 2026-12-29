function Welcome({ name, department }) {
  return <h2>Welcome, {name} ({department})</h2>;
}

export default function App() {
  return <Welcome name="Asha" department="CSE" />;
}
