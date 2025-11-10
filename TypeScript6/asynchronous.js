"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
console.log("Fetching data");
setTimeout(() => console.log("data received...."), 5000);
console.log("completed data");
//CALLBACK FUNCTION
function fetchData(callback) {
    console.log("data started fetching..");
    setTimeout(() => {
        console.log("data fetched..");
        callback();
    }, 4000);
}
fetchData(() => {
    console.log("data started processing..");
});
// PROMISE
let promise = new Promise((resolve, reject) => {
    setTimeout(() => resolve("data fetched.."), 2000);
});
promise.then(result => {
    console.log(result);
});
//FETCH API
fetch("https://jsonplaceholder.typicode.com/posts/6")
    .then(response => response.json())
    .then(data => console.log(data))
    .catch(error => console.log("Error:", error));
// ASYNC AWAIT
async function getData() {
    try {
        const response = await fetch("https://jsonplaceholder.typicode.com/posts/6");
        const data = await response.json();
        console.log(data);
    }
    catch (error) {
        console.log("Error: ", error);
    }
}
getData();
