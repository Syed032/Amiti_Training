import { Component, h } from '@stencil/core';
import state from '../../store/app-store';

@Component({
  tag: 'app-header',
  styleUrl: 'app-header.css',
  shadow: true,
})
export class AppHeader {
  render() {
    return (
      <header>
        <h1>Welcome {state.username ? state.username : 'Guest'}</h1>
        <p>Theme: {state.theme}</p>
      </header>
    );
  }
}
