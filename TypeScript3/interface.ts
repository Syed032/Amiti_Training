interface info{
    name:string,
    age:number,
    place:string
}

interface teacher extends info{
    subject:string
}

var studentObj:info={
    name:"syed",
    age:22,
    place:"bangalore"

}
console.log(studentObj);

var teacherDetails:teacher={
    name:"syed",
    age:22,
    place:"bangalore",
    subject:"maths"
}
console.log(teacherDetails);

