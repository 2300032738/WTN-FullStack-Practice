interface Describable {
  describe(): string;
}

class Person {
  constructor(public name: string) {}
}

class Student extends Person implements Describable {
  constructor(public id: number, name: string, public marks: number) {
    super(name);
  }
  describe(): string {
    return `${this.id}: ${this.name} scored ${this.marks}`;
  }
}

const students: Student[] = [new Student(1, 'Asha', 85), new Student(2, 'Ravi', 72)];
students.forEach(s => console.log(s.describe()));
export {};
