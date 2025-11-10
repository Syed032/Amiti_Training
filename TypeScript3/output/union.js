var a = "syed";
a = 101;
console.log(a);
function sampleDemo() {
    var a = 4;
    if (a > 3) {
        return ["syed", "rehman", "abdul"];
    }
    return "syed";
}
console.log(sampleDemo());
function samDemo(item2, item3, item1) {
    if (typeof item1 == 'string') {
        console.log((item2 + item3) + item3);
    }
    else {
        console.log(item2 + item3);
    }
}
samDemo(10, 10, "The addition of two numbers is ");
