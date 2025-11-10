import { Component, h, Prop, State } from '@stencil/core';
// import { ref } from 'process';


@Component({
    tag: 'side-drawer',
    styleUrl: 'side-drawer.css',
    shadow: true
})
export class SideDrawer {

    @State() showContactInfo = false;



    @Prop({ reflect: true }) title: string;
    @Prop({ reflect: true, mutable: true }) open: boolean = false;


    closeDrawer() {
        this.open = false;
    }

    onContentChange(content: string) {
        this.showContactInfo = content === 'contact'
    }

    render() {
        // let content =null;
        // if(this.open)
        // {
        //     content = (
        //     <aside>
        //         <header><h1>{this.title}</h1></header>
        //         <main>
        //             <slot>

        //             </slot>
        //         </main>
        //     </aside>
        // );
        // }
        // return content;
        let mainContent = <slot />;
        if (this.showContactInfo) {
            mainContent = (
                <div class="contact-info">
                    <h2>Contact Infomation</h2>
                    <p>You can reach us via phone or email</p>
                    <ul>
                        <li>Phone: 7899447395</li>
                        <li>Email: <a href="mailto:syedabdul@gmail.com">syedabdul@gmail.com</a></li>
                    </ul>
                </div>
            );
        }






        return [
            
            <div class="backdrop" onClick={() => this.closeDrawer()} />,
                
            <aside>
                <header>
                    <h1>{this.title}</h1>
                    <button onClick={this.closeDrawer.bind(this)}>X</button>
                </header>
                <section id="tabs">
                    <button class={!this.showContactInfo?'active':''} onClick={this.onContentChange.bind(this, 'nav')}>Navigation</button>
                    <button class={this.showContactInfo?'active':''} onClick={this.onContentChange.bind(this, 'contact')}>Contact</button>
                </section>
                <main>
                    {mainContent}
                </main>
            </aside>
        ];
    }
}