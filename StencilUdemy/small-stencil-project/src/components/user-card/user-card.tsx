import { Component, h, Prop, State,Event, EventEmitter } from '@stencil/core';


@Component({
    tag: 'user-card',
    styleUrl: 'user-card.css'
})
export class UserCard {

    @Prop() name:string;
    @Prop() email:string;

    @State() likes:number=0;

    @Event() liked: EventEmitter<number>;


  handleLike = () => {
    this.likes++;
    this.liked.emit(1);
  }
    
    render() {
        return (
            <div class="card">
                <h2>{this.name}</h2>
                <p>{this.email}</p>
                <p>Likes : {this.likes}</p>
                <button onClick={this.handleLike}>❤️</button>
            </div>
        );
    }
}