import { Component, h, Event,EventEmitter} from '@stencil/core';


@Component({
    tag: 'child-emitter',
    styleUrl: 'child-emitter.css',
    shadow:true
})
export class ChildEmitter {

    @Event() messageSent:EventEmitter<string>

    sendMessage()
    {
        this.messageSent.emit('hello i am from child component..')
    }
    
    render() {
        return (
            <button onClick={()=> this.sendMessage()}>Send Message</button>
        );
    }
}