// class CanEat {
//     eat() {
//         console.log("Eating...");
//     }
// }

// class CanWalk {
//     walk() {
//         console.log("Walking...");
//     }
// }

// class Person {}  // NO semicolon

// interface Person extends CanEat, CanWalk {}  // optional for TS

// Object.assign(Person.prototype, CanEat.prototype, CanWalk.prototype);

// const person = new Person();
// person.eat();  // ✅ Works
// person.walk(); // ✅ Works



function demo<T>(a:T):T{
    return a;
}

console.log(demo(5));