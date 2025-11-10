import { createStore } from '@stencil/store';

// Create a global reactive store
const { state } = createStore({
  selectedMenu: 'home'  // default value
});

export default state;
