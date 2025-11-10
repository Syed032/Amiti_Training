import { Component, h, State } from '@stencil/core';


@Component({
    tag: 'custom-clock',
    styleUrl: 'custom-clock.css'
})
export class CustomClock {

    @State() time:string=new Date().toLocaleTimeString('en-us',{hour12:true});

    timer:number;

    connectedCallback()
    {
        this.timer=window.setInterval( ()=>{
            this.time=new Date().toLocaleTimeString('en-us',{hour12:true});
        },1000);
    }
    
    disconnectedCallback() {
        window.clearInterval(this.timer);
    }

    render() {
        return(
            <div>
            <h2>Current Time</h2>
            <p>{this.time}</p>
        </div>
        );
    }
}