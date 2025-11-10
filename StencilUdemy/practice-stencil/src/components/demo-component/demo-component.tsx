import { Component, h, Prop, State } from '@stencil/core';


@Component({
    tag: 'demo-component',
    styleUrl: 'demo-component.css',
    shadow:true
})
export class DemoComponent {

    @Prop() name:string="Guest";
    @State() count:number=0;
    

    increment=()=>{
        this.count=this.count+1;
    }
    
    render() {
        return [
            <h1>My name is {this.name}</h1>,

            <button onClick={this.increment}>click me</button>,

            <p>{this.count}</p>
        ]
    }
}