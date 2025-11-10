"use strict";
// console.log("Data started fetching..");
Object.defineProperty(exports, "__esModule", { value: true });
// setTimeout( ()=> {
//     console.log("Data Fetched..")
// },5000);
// console.log("Data is ready..")
// function getData(callback:()=>void)
// {
//     console.log("data started fetching..");
//     setTimeout( ()=> {
//         console.log("Data fetched successfully")
//     },5000)
//     callback();
// }
// getData(()=>{
//     console.log("Data fetched")
// })
fetch("https://jsonplaceholder.typicode.com/posts/6")
    .then(result => result.json())
    .then(data => console.log(data))
    .catch(error => console.log("Error: ", error));
async function getData() {
    try {
        const result = await fetch("https://jsonplaceholder.typicode.com/posts/2");
        const data = await result.json();
        console.log(data);
    }
    catch (error) {
        console.log("Error: ", error);
    }
}
getData();
