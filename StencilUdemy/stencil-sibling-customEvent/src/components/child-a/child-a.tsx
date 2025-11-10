import { Component, Event, EventEmitter, h } from '@stencil/core';

@Component({
  tag: 'child-a',
  styleUrl: 'child-a.css',
  shadow: true,
})
export class ChildA {

  // Define an event
  @Event() messageSent: EventEmitter<string>;

  private sendMessage() {
    // Emit custom event with data
    this.messageSent.emit('Hello from Child A!');
  }

  render() {
    return (
      <div>
        <h3>Child A</h3>
        <button onClick={() => this.sendMessage()}>Send Message</button>
      </div>
    );
  }
}
