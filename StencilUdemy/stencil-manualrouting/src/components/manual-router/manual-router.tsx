import { Component, h, State } from '@stencil/core';

@Component({
  tag: 'manual-router',
  styleUrl: 'manual-router.css',
  shadow: true
})
export class ManualRouter {
  @State() currentPage: string = 'home';

  // Lifecycle method — runs once component is added to DOM
  componentWillLoad() {
    // Check URL path when page loads
    const path = window.location.pathname.replace('/', '');
    this.currentPage = path || 'home';

    // Listen to browser back/forward buttons
    window.addEventListener('popstate', () => {
      const newPath = window.location.pathname.replace('/', '');
      this.currentPage = newPath || 'home';
    });
  }

  // Helper function to navigate and change URL
  navigate(page: string) {
    this.currentPage = page;
    window.history.pushState({}, '', `/${page}`); // updates URL without reload
  }

  render() {
    let page;
    if (this.currentPage === 'home') {
      page = <home-page></home-page>;
    } else if (this.currentPage === 'about') {
      page = <about-page></about-page>;
    } else {
      page = <h3>404 - Page not found</h3>;
    }

    return (
      <div>
        <nav>
          <button onClick={() => this.navigate('home')}>Home</button>
          <button onClick={() => this.navigate('about')}>About</button>
        </nav>
        <div>{page}</div>
      </div>
    );
  }
}
