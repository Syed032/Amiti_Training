interface collegeDetails{
    name:string;

    displayTeacherName():void;
    getStudentDetails():string[];
}

class Student implements collegeDetails
{
    name:string;
    constructor(cName:string)
    {
        this.name=cName;
    }

    displayTeacherName(): void {
        console.log("Syed","Abdul","Rehman");
    }

    getStudentDetails(): string[] {
        return ['Neha','Kousar','NehaRehman'];
    }
}

var student1=new Student("kousar");
student1.displayTeacherName();
console.log(student1.getStudentDetails());