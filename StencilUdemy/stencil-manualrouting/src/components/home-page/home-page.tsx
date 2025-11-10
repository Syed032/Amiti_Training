import { Component, h } from '@stencil/core';

@Component({
  tag: 'home-page',
  styleUrl: 'home-page.css',
  shadow: true
})
export class HomePage {
  render() {
    return <h3>Welcome to Home Page!</h3>;
  }
}
