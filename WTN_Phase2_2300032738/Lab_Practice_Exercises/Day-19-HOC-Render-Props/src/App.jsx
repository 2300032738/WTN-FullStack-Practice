import { useEffect, useState } from 'react';

function withLogger(Wrapped) {
  return function Logged(props) {
    useEffect(() => { console.log(`${Wrapped.name} mounted`, props); }, []);
    return <Wrapped {...props} />;
  };
}

function StudentList({ items }) { return <ul>{items.map(i => <li key={i}>{i}</li>)}</ul>; }
function CourseList({ items }) { return <ol>{items.map(i => <li key={i}>{i}</li>)}</ol>; }
const LoggedStudents = withLogger(StudentList);
const LoggedCourses = withLogger(CourseList);

function Toggle({ render }) {
  const [on, setOn] = useState(false);
  return render(on, () => setOn(!on));
}

export default function App() {
  return (
    <>
      <LoggedStudents items={['Asha', 'Ravi']} />
      <LoggedCourses items={['Java', 'React']} />
      <Toggle render={(on, flip) => <button onClick={flip}>{on ? 'Hide' : 'Show'} details{on && ': CSE'}</button>} />
    </>
  );
}
