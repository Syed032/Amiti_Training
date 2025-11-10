import { Component, h } from '@stencil/core';

@Component({
    tag: 'app-root',
    styleUrl: 'app-root.css',
    shadow: true
})
export class AppRoot {
    render() {
        return (
            <div class="app-container">
                <h1>Your Smart Dashboard — Customize.. Control.. Create..</h1>
                <dashboard-main></dashboard-main>
            </div>
        );
    }

}
