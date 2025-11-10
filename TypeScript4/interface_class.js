"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
class Student {
    name;
    constructor(cName) {
        this.name = cName;
    }
    displayTeacherName() {
        console.log("Syed", "Abdul", "Rehman");
    }
    getStudentDetails() {
        return ['Neha', 'Kousar', 'NehaRehman'];
    }
}
var student1 = new Student("kousar");
student1.displayTeacherName();
console.log(student1.getStudentDetails());
