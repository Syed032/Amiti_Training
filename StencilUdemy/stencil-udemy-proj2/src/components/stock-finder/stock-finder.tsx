import { Component, h } from '@stencil/core';


@Component({
    tag: 'stock-finder',
    styleUrl: 'stock-finder.css'
})
export class StockFinder {
    stockNameInput: HTMLInputElement;

    onFindStock()
    {
        fetch(``)
    }
    
    render() {
        return[

            <form action="" onSubmit={this.onFindStock.bind(this)}>
                <input type="text" name="" id="stock-symbol" ref={el => (this.stockNameInput=el)} />
                <button type='submit'>Find!</button>
            </form>
        ]
    }
}