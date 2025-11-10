function demo(a:number,b:number,text?:string){
    if(text)
    {
        console.log(text+(a+b));
    }
    else{
        console.log(a+b);
    }
}

demo(10,20);
demo(10,10,"Addition: ",);