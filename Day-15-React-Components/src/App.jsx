import { students } from './students';

const Header = () => <h1>Student Management</h1>;
const Footer = () => <footer>WTN practice</footer>;
const StudentCard = ({ student }) => <div><b>{student.name}</b> - {student.department}</div>;
const StudentList = ({ items }) => <section>{items.map(s => <StudentCard key={s.id} student={s} />)}</section>;
const StudentDetails = ({ student }) => <p>Details: ID {student.id}, marks {student.marks}</p>;

export default function App() {
  return (
    <>
      <Header />
      <StudentList items={students} />
      <StudentDetails student={students[0]} />
      <Footer />
    </>
  );
}
