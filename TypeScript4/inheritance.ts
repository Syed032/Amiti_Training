class Auth{

    login(username:string,password:string)
    {
        if(username && password)
        {
            return "login"
        }
        else{
            return "student has not logged in"
        }
    }
}

class Student extends Auth{

    result(marks:number)
    {
        if(marks<30)
        {
            return "fail";
        }
        else{
            return "pass"
        }
    }
}

var s1=new Student();
console.log(s1.login("syed","1234"));
console.log(s1.result(20));