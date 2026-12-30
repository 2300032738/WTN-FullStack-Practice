import { Component, useEffect, useRef, useState } from 'react';

class ClassTimer extends Component {
  state = { seconds: 0 };
  componentDidMount() { this.id = setInterval(() => this.setState(s => ({ seconds: s.seconds + 1 })), 1000); }
  componentDidUpdate() { console.log('class updated', this.state.seconds); }
  componentWillUnmount() { clearInterval(this.id); }
  render() { return <p>Class timer: {this.state.seconds}</p>; }
}

function HookTimer() {
  const [seconds, setSeconds] = useState(0);
  useEffect(() => {
    const id = setInterval(() => setSeconds(s => s + 1), 1000);
    return () => clearInterval(id); // unmount
  }, []); // mount
  useEffect(() => { console.log('hook updated', seconds); }, [seconds]); // mount and update
  return <p>Hook timer: {seconds}</p>;
}

export default function App() {
  const input = useRef(null);
  const box = useRef(null);
  const [text, setText] = useState('');
  const [show, setShow] = useState(true);

  function submit(e) {
    e.preventDefault();
    alert(input.current.value);
  }

  return (
    <>
      <form onSubmit={submit}>
        <input ref={input} onChange={e => setText(e.target.value)} />
        <button>Submit</button>
      </form>
      <p>Typed: {text}</p>
      <button onClick={() => input.current.focus()}>Focus input</button>
      <div ref={box}>Box</div>
      <button onClick={() => (box.current.style.background = 'yellow')}>Colour the box</button>
      <button onClick={() => setShow(!show)}>Mount/unmount timers</button>
      {show && <><ClassTimer /><HookTimer /></>}
    </>
  );
}
