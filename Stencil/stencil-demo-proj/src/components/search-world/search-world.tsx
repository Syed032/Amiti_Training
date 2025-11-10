import { Component, h, State } from '@stencil/core';

@Component({
  tag: 'search-world',
  styleUrl: 'search-world.css',
  shadow: true
})
export class SearchWorld {

  @State() searchText: string = '';
  @State() searchResult: { name: string; region: string }[] = [];
  @State() message: string = '';

  onUserInput(event: Event) {
    this.searchText = (event.target as HTMLInputElement).value;
  }

  searchFromAPI() {
    if (this.searchText.trim() === '') {
      this.message = 'Please enter a company name.';
      this.searchResult = [];
      return;
    }

    this.message = 'Searching...';

    fetch(`https://www.alphavantage.co/query?function=SYMBOL_SEARCH&keywords=${this.searchText}&apikey=demo`)
      .then(res => res.json())
      .then(parsedRes => {
        const metaData = parsedRes['bestMatches'];
        if (!metaData || metaData.length === 0) {
          this.searchResult = [];
          this.message = 'No data found!';
          return;
        }

        this.searchResult = metaData.map((d: any) => ({
          name: d['2. name'],
          region: d['4. region']
        }));

        this.message = '';
      })
      .catch(() => {
        this.message = 'Error fetching data!';
      });
  }

  render() {
    return (
      <div class="min-search-div">
        <input
          type="text"
          class="my-input-textbox"
          value={this.searchText}
          onInput={this.onUserInput.bind(this)}
          placeholder="Enter company name..."
        />
        <button class="btn-react" onClick={this.searchFromAPI.bind(this)}>Search it!</button>

        <p>{this.message}</p>

        <table id="api-table">
          {this.searchResult.map(r => (
            <tr>
              <td>{r.name}</td>
              <td>{r.region}</td>
            </tr>
          ))}
        </table>
      </div>
    );
  }
}




// import { Component, h, Prop, State } from '@stencil/core';

// @Component({
//   tag: 'search-world',
//   styleUrl: 'search-world.css',
//   shadow: true
// })
// export class SearchWorld {

//   // ✅ change Prop → State (because you are typing inside component)
//   @State() searchText: string = '';

//   @State() searchResult: { name: string; marketOpen: string }[] = [];
//   @State() userInput: string = '';

//   // ✅ input function remains same
//   onUserInput(event: Event) {
//     this.userInput = (event.target as HTMLInputElement).value;
//     this.searchText = this.userInput;
//   }

//   // ✅ fixed small error handling for API response
//   searchFromAPI() {
//     fetch('https://www.alphavantage.co/query?function=SYMBOL_SEARCH&keywords=' + this.searchText + '&apikey=demo')
//       .then(res => res.json())
//       .then(parsedRes => {
//         const metaData = parsedRes['bestMatches'];
//         if (!metaData) {
//           alert('No results found!');
//           this.searchResult = [];
//           return;
//         }

//         this.searchResult = metaData.map((d: any) => {
//           return {
//             name: d['2. name'],
//             marketOpen: d['5. marketOpen']
//           };
//         });

//         console.log(this.searchResult);
//       })
//       .catch(err => console.error('Error:', err));
//   }

//   render() {
//     return (
//       <div class="min-search-div">
//         <input
//           type="text"
//           class="my-input-textbox"
//           value={this.searchText}
//           onInput={this.onUserInput.bind(this)}
//           placeholder="Enter company name..."
//         />
//         <button class="btn-react" onClick={this.searchFromAPI.bind(this)}>Search it!</button>

//         <hr />
//         <br /><br />

//         <table id="api-table">
//           {this.searchResult.map(r => (
//             <tr>
//               <td>{r.name}</td>
//               <td>{r.marketOpen}</td>
//             </tr>
//           ))}
//         </table>
//       </div>
//     );
//   }
// }
