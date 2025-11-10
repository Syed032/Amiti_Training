"use strict";
// function getDetails(name:string="neha", address:string="rehman")
// {
//     console.log(name , address);
// }
Object.defineProperty(exports, "__esModule", { value: true });
// getDetails("syed","kousar");
// getDetails();
// let direction: "up"|"down"|"right"|"left";
// direction="up";
// enum Roles{
//     admin,
//     teacher,
//     student,
//     guest
// }
// let post:Roles=Roles.admin;
// console.log(post);
// enum status{
//     SUCCESS="sucess",
//     FAIL="error"
// }
// let state:status=status.FAIL;
// console.log(state);
class Employee {
    id;
    name;
    constructor(id, name) {
        this.id = id;
        this.name = name;
    }
    display() {
        return `My name is ${this.name} and my id is ${this.id}`;
    }
}
var e1 = new Employee(20002, "syed");
console.log(e1.display());
//--------------------------------------------------------------------------------//
class Manager extends Employee {
    department;
    constructor(id, name, department) {
        super(id, name);
        this.department = department;
    }
}
var m1 = new Manager(1001, "kushaal", "Accounts");
console.log(m1.department);
console.log();
console.log(m1.display());
