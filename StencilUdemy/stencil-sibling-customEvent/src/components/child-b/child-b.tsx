import { Component, Prop, h } from '@stencil/core';

@Component({
  tag: 'child-b',
  styleUrl: 'child-b.css',
  shadow: true,
})
export class ChildB {

  // Receive data from parent
  @Prop() receivedMessage: string;

  render() {
    return (
      <div>
        <h3>Child B</h3>
        <p>{this.receivedMessage ? this.receivedMessage : 'No message yet'}</p>
      </div>
    );
  }
}
