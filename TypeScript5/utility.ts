interface details{
    name:string;
    age:number;

}

// PARTIAL TYPE
var student1:Partial<details>={
    name:"syed"
}
console.log(student1);


// REQUIRED TYPE
var student2:Required<details>={
    name:"syed",
    age:22
}
console.log(student2);


// READ ONLY TYPE
var student3:Readonly<details>={
    name:"syed",
    age:33
}
console.log(student3);



var student4:Pick<details,"name">={
    name:"syed"
}
console.log(student4);