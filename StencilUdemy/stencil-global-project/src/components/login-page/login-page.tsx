import { Component, h } from '@stencil/core';
import state from '../../store/app-store';

@Component({
  tag: 'login-page',
  styleUrl: 'login-page.css',
  shadow: true,
})
export class LoginPage {
  handleLogin() {
    state.username = 'Syed Abdul Rehman';
    state.isLoggedIn = true;
  }

  render() {
    return (
      <div>
        <h2>Login Page</h2>
        <button onClick={() => this.handleLogin()}>Login</button>
      </div>
    );
  }
}
