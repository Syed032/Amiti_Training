// function getDetails(name:string="neha", address:string="rehman")
// {
//     console.log(name , address);
// }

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


class Employee
{
    private id:number;
    public name:string;

    constructor(id:number,name:string)
    {
        this.id=id;
        this.name=name;
    }

    display():string{
        return `My name is ${this.name} and my id is ${this.id}`;
    }

}

var e1=new Employee(20002,"syed");
console.log(e1.display())


//--------------------------------------------------------------------------------//


class Manager extends Employee
{
    constructor(id:number,name:string,public department:string)
    {
        super(id,name);

    }

}

var m1=new Manager(1001,"kushaal","Accounts");
console.log(m1.department);
console.log();
console.log(m1.display())
