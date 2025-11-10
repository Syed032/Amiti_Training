import { Component, h } from '@stencil/core';
import state from '../../store/app-store';

@Component({
  tag: 'user-profile',
  styleUrl: 'user-profile.css',
  shadow: true,
})
export class UserProfile {
  toggleTheme() {
    state.theme = state.theme === 'light' ? 'dark' : 'light';
  }

  render() {
    return (
      <div>
        <h2>User Profile</h2>
        <button onClick={() => this.toggleTheme()}>
          Switch to {state.theme === 'light' ? 'Dark' : 'Light'} Mode
        </button>
      </div>
    );
  }
}
