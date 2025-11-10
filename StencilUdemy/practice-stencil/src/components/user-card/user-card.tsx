import { Component, Host, Prop, State, h } from '@stencil/core';

@Component({
  tag: 'user-card',
  styleUrl: 'user-card.css',
  shadow: true,
})
export class UserCard {

  @Prop() name:string;
  @Prop() email:string;

  @State() visible:boolean=true;

  toggle=()=>
  {
    this.visible=!this.visible;
  }


  render() {
    return [
      <div>
        <h3>{this.name}</h3>
        <p>{this.email}</p>
      </div>,

      <div>
        <button onClick={this.toggle}>Toggle</button>
        {this.visible && <p>hello i am visible</p>}
      </div>
    ];
  }
}
