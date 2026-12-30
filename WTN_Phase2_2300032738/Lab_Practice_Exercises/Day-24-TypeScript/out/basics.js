"use strict";
const college = 'WTN';
let count = 3;
const active = true;
const marks = [85, 72, 38];
function average(values) {
    let total = 0;
    for (const v of values)
        total += v;
    return total / values.length;
}
console.log(college, count, active, average(marks).toFixed(2));
for (const m of marks) {
    if (m >= 40)
        console.log(m, 'Pass');
    else
        console.log(m, 'Fail');
}
