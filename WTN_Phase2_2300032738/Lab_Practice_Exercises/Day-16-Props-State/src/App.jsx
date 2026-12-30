import { useState } from 'react';
import { students } from './students';

const StudentCard = ({ id, name, department, marks }) => <p>{id}. {name} - {department} - {marks}</p>;

function Counter() {
  const [count, setCount] = useState(0);
  return <button onClick={() => setCount(c => c + 1)}>Count: {count}</button>;
}

function MarksCalculator() {
  const [marks, setMarks] = useState(['', '', '']);
  const total = marks.reduce((sum, m) => sum + Number(m), 0);
  const filled = marks.every(m => m !== '' && Number(m) >= 0 && Number(m) <= 100);
  const pass = marks.every(m => Number(m) >= 40);
  return (
    <div>
      {marks.map((m, i) => (
        <input key={i} type="number" min="0" max="100" placeholder={`Subject ${i + 1}`} value={m}
          onChange={e => setMarks(marks.map((x, j) => (j === i ? e.target.value : x)))} />
      ))}
      {filled
        ? <p>Total {total}, Average {(total / 3).toFixed(2)}, {pass ? 'Pass' : 'Fail'}</p>
        : <p>Enter three marks from 0 to 100</p>}
    </div>
  );
}

export default function App() {
  const [query, setQuery] = useState('');
  const found = students.filter(s => s.name.toLowerCase().includes(query.toLowerCase()));
  return (
    <>
      <Counter />
      <MarksCalculator />
      <input placeholder="Search by name" value={query} onChange={e => setQuery(e.target.value)} />
      {found.map(s => <StudentCard key={s.id} {...s} />)}
    </>
  );
}
