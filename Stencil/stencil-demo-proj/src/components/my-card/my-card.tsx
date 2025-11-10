import { Component, h, Prop, State } from '@stencil/core';


@Component({
    tag: 'my-card',
    styleUrl: 'my-card.css'
})
 
export class MyCard {

    @Prop({mutable:true}) name:string;
    @State() showReactTab=false;
    @State() showStencilTab=false;
    
    // changeStates()
    // {
    //     this.name='working in Amiti'
    // }


    onContentChange(content:string)
    {
        if(content=='reacttab')
        {
            this.showReactTab=true;
            this.showStencilTab=false;
        }
        else if(content=='stenciltab')
        {
            this.showReactTab=false;
            this.showStencilTab=true;
        }
        else{
            this.showReactTab=false;
            this.showStencilTab=false;
        }
    }

    onUserInput(event:Event)
    {
        this.name=(event.target as HTMLInputElement).value;
    }
    
    
    render() {

        let reactContent=(
            <div>
                <div class="card-custom" id="react-div">
                    hello.. from React <br /><br /> Live Users
                    <button class="btn-react small-btn">Get React Users</button> <br /><br />
                </div>
            </div>
        );

        let stencilContent=(
            <div>
                <div class="card-custom" id="react-div">
                    hello.. from Stencil <br /><br /> Live Users
                    <button class="btn-stencil small-btn">Get Stencil Users</button> <br /><br />
                </div>
            </div>
        );

        let contentToDisplay=null;
        if(this.showReactTab){
            contentToDisplay=reactContent;
        }else if(this.showStencilTab){
            contentToDisplay=stencilContent;
        }


        let mainContent=(
            <div class="my-card-wrapper">
                <h1>Hi, all - I'm {this.name} </h1>
                <button class="btn-react" onClick={this.onContentChange.bind(this,'reacttab')}>React</button>
                <button class="btn-stencil" onClick={this.onContentChange.bind(this,'stenciltab')}>Stencil</button>

                {contentToDisplay}
                <h></h>
                <h3>Two way data binding</h3>
                <input type="text" class="my-input-textbox"  onInput={this.onUserInput.bind(this)} value={this.name}></input>
            </div>
        )

        return mainContent;
    }
}