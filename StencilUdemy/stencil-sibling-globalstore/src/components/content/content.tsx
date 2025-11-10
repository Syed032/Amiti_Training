import { Component, h } from '@stencil/core';
import state from '../../global/store';

@Component({
  tag: 'app-content',  // ✅ Must be unique (different from app-sidebar)
  styleUrl: 'content.css',
  shadow: true
})
export class Content {
  render() {
    return (
      <div>
        <h3>Current Section: {state.selectedMenu}</h3>
      </div>
    );
  }
}
