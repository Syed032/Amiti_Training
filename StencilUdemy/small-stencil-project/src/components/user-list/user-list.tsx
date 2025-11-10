import { Component, h, State } from '@stencil/core';

@Component({
  tag: 'user-list',
  styleUrl: 'user-list.css',
  shadow: true
})
export class UserList {

  @State() totalLikes: number = 0;

  users = [
    { name: 'Syed Abdul Rehman', email: 'syed@example.com' },
    { name: 'John Doe', email: 'john@example.com' },
    { name: 'Jane Smith', email: 'jane@example.com' },
  ];

  handleUserLiked = (event) => {
    this.totalLikes += event.detail; // event.detail = 1
  }

  render() {
    return (
      <div>
        <h2>User List</h2>
        <p>Total Likes: {this.totalLikes}</p>
        <div style={{display: 'flex', gap: '10px'}}>
          {this.users.map(user => (
            <user-card  
              name={user.name} 
              email={user.email} 
              onLiked={(event) => this.handleUserLiked(event)}
            ></user-card>
          ))}  
        </div>
      </div>
    )
  }
}
