import { Component, h, Event, EventEmitter } from '@stencil/core';

@Component({
  tag: 'event-emitter',
  shadow: true
})
export class EventEmitters {
  @Event() clicked: EventEmitter<string>;

  handleClick = () => {
    this.clicked.emit("Button clicked!");
  }

  render() {
    return <button onClick={this.handleClick}>Click Me!</button>;
  }
}
