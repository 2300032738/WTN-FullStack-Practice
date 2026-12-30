class Person {
    constructor(name) {
        this.name = name;
    }
}
class Student extends Person {
    constructor(id, name, marks) {
        super(name);
        this.id = id;
        this.marks = marks;
    }
    describe() {
        return `${this.id}: ${this.name} scored ${this.marks}`;
    }
}
const students = [new Student(1, 'Asha', 85), new Student(2, 'Ravi', 72)];
students.forEach(s => console.log(s.describe()));
export {};
