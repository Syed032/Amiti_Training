import { Component, h } from '@stencil/core';
import state from '../../global/store';

@Component({
  tag: 'app-sidebar',  // ✅ Unique tag name
  styleUrl: 'sidebar.css',
  shadow: true
})
export class Sidebar {
  handleClick(menu: string) {
    state.selectedMenu = menu;
  }

  render() {
    return (
      <div>
        <h3>Sidebar</h3>
        <button onClick={() => this.handleClick('home')}>Home</button>
        <button onClick={() => this.handleClick('settings')}>Settings</button>
      </div>
    );
  }
}
