import { Component, h, State } from '@stencil/core';

@Component({
  tag: 'parent-listener',
  shadow: true
})
export class ParentListener {
  @State() receivedMessage: string = '';

  // handler receives the CustomEvent typed with payload
  private onChildMessage(event: CustomEvent<string>) {
    // event.detail contains emitted payload
    this.receivedMessage = event.detail;
  }

  render() {
    return (
      <div>
        <h3>Parent</h3>
        <p>Message from child: {this.receivedMessage}</p>

        {/* listen to 'messageSent' by using 'onMessageSent' prop */}
        <child-emitter onMessageSent={(e) => this.onChildMessage(e as CustomEvent<string>)}></child-emitter>
      </div>
    );
  }
}
