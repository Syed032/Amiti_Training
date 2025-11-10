import { Component, h } from '@stencil/core';

@Component({
  tag: 'about-page',
  styleUrl: 'about-page.css',
  shadow: true
})
export class AboutPage {
  render() {
    return <h3>About Us Page</h3>;
  }
}
