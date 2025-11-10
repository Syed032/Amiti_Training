import { Component, h, State } from '@stencil/core';

@Component({
  tag: 'parent-app',
  styleUrl: 'parent-app.css',
  shadow: true,
})
export class ParentApp {
  @State() messageFromA: string = '';

  // Event listener for Child A
  private handleMessage(event: CustomEvent<string>) {
    this.messageFromA = event.detail; // Update state with data from Child A
  }

  render() {
    return (
      <div>
        <h2>Parent Component</h2>

        {/* Listen to custom event from child-a */}
        <child-a onMessageSent={(event) => this.handleMessage(event)}></child-a>

        {/* Pass state data as prop to child-b */}
        <child-b receivedMessage={this.messageFromA}></child-b>
      </div>
    );
  }
}
