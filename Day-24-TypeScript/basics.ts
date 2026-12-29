const college: string = 'WTN';
let count: number = 3;
const active: boolean = true;
const marks: number[] = [85, 72, 38];

function average(values: number[]): number {
  let total = 0;
  for (const v of values) total += v;
  return total / values.length;
}

console.log(college, count, active, average(marks).toFixed(2));
for (const m of marks) {
  if (m >= 40) console.log(m, 'Pass');
  else console.log(m, 'Fail');
}
