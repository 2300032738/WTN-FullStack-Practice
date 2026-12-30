const http = require('http');
const fs = require('fs');
const path = require('path');

const students = [{ id: 1, name: 'Asha', department: 'CSE' }];

http.createServer((req, res) => {
  if (req.url === '/students') {
    res.writeHead(200, { 'Content-Type': 'application/json' });
    res.end(JSON.stringify(students));
  } else if (req.url === '/file') {
    res.writeHead(200, { 'Content-Type': 'text/plain' });
    fs.createReadStream(path.join(__dirname, 'server.cjs')).pipe(res); // stream
  } else {
    res.writeHead(404);
    res.end('Not found');
  }
}).listen(3000, () => console.log('http://localhost:3000/students'));

console.log(Buffer.from('hello').toString('base64')); // buffer
