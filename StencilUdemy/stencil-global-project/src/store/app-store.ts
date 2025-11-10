import { createStore } from '@stencil/store';

const { state, onChange } = createStore({
  username: '',
  theme: 'light',
  isLoggedIn: false,
});

// (Optional) Log changes for debugging
onChange('username', value => {
  console.log('Username changed to:', value);
});

export default state;
