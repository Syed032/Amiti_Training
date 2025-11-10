function getInfo()
{
    const userInput=document.getElementById("username") as HTMLInputElement

    const name:String=userInput.value;

    const emailInput=document.getElementById("email") as HTMLInputElement

    const email:String=emailInput.value;

    const ageInput=document.getElementById("age") as HTMLInputElement

    const age:String=ageInput.value;

    console.log(name,email,age);
}