import { Component, h, State, Element } from '@stencil/core';

@Component({
  tag: 'dashboard-main',
  styleUrl: 'dashboard-main.css',
  shadow: true,
})
export class DashboardMain {
  @Element() el: HTMLElement;
  @State() widgets: any[] = [];
  @State() activeWidget: any = null;
  @State() darkMode: boolean = false;
  @State() weatherData: any = null;
  @State() weatherLoading: boolean = false;
  @State() weatherError: string = '';

  @State() currentMonth: number = new Date().getMonth();
  @State() currentYear: number = new Date().getFullYear();

  weekDays = ['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];
  monthNames = [
    'January', 'February', 'March', 'April', 'May', 'June',
    'July', 'August', 'September', 'October', 'November', 'December'
  ];

  getDaysInMonth(month: number, year: number) {
    const daysInMonth = new Date(year, month + 1, 0).getDate();
    const firstDay = new Date(year, month, 1).getDay();
    const daysArray = [];

    // Empty slots for days before the month starts
    for (let i = 0; i < firstDay; i++) {
      daysArray.push(0);
    }

    // Actual days
    for (let d = 1; d <= daysInMonth; d++) {
      daysArray.push(d);
    }

    return daysArray;
  }

  changeMonth(offset: number) {
    let newMonth = this.currentMonth + offset;
    let newYear = this.currentYear;

    if (newMonth < 0) {
      newMonth = 11;
      newYear--;
    } else if (newMonth > 11) {
      newMonth = 0;
      newYear++;
    }

    this.currentMonth = newMonth;
    this.currentYear = newYear;
  }


  componentWillLoad() {
    const saved = localStorage.getItem('widgets');
    if (saved) {
      this.widgets = JSON.parse(saved);
    }

    const savedTheme = localStorage.getItem('theme');
    this.darkMode = savedTheme === 'dark';
  }

  componentDidLoad() {
    this.applyTheme();
  }

  applyTheme() {
    if (this.darkMode) {
      this.el.classList.add('dark-mode');
    } else {
      this.el.classList.remove('dark-mode');
    }
  }

  toggleTheme = () => {
    this.darkMode = !this.darkMode;
    localStorage.setItem('theme', this.darkMode ? 'dark' : 'light');
    this.applyTheme();
  };

  saveWidgets() {
    localStorage.setItem('widgets', JSON.stringify(this.widgets));
  }

  addWidget(type: string) {
    const imgMap = {
      calendar: 'assets/images/calendar.png',
      todo: 'assets/images/todo.jpg',
      weather: 'assets/images/weather.jpg',
    };

    this.widgets = [
      ...this.widgets,
      { type, img: imgMap[type], expanded: false },
    ];
    this.saveWidgets();
  }

  removeWidget(index: number) {
    this.widgets.splice(index, 1);
    this.widgets = [...this.widgets];
    this.saveWidgets();
  }

  openWidget(index: number) {
    this.activeWidget = this.widgets[index];
    if (this.activeWidget.type === 'weather') {
      this.fetchWeather();
    }
  }

  closeWidget() {
    this.activeWidget = null;
    this.weatherData = null;
    this.weatherError = '';
  }

  async fetchWeather() {
    this.weatherLoading = true;
    this.weatherError = '';

    try {
      const apiKey = 'fc6aca2f5058978b9cfa622936622828';
      const city = 'Tumakuru';
      const url = `https://api.openweathermap.org/data/2.5/weather?q=${city}&appid=${apiKey}&units=metric`;

      const res = await fetch(url);

      if (!res.ok) {
        throw new Error(`HTTP Error! Status: ${res.status}`);
      }

      const data = await res.json();
      this.weatherData = {
        city: data.name,
        temp: data.main.temp,
        condition: data.weather[0].main,
      };
    } catch (err) {
      this.weatherError = 'Unable to load weather';
      console.error(err);
    } finally {
      this.weatherLoading = false;
    }
  }




  render() {
    return (
      <div class="dashboard-container">
        <h1>Hey there! Let’s organize your day</h1>

        <div class="button-container">
          <button onClick={() => this.addWidget('calendar')}>Add Calendar</button>
          <button onClick={() => this.addWidget('todo')}>Add To-Do</button>
          <button onClick={() => this.addWidget('weather')}>Add Weather</button>
          <button class="theme-toggle" onClick={this.toggleTheme}>
            {this.darkMode ? 'Light Mode' : 'Dark Mode'}
          </button>
        </div>

        <div class="widgets-section">
          {this.widgets.map((widget, index) => (
            <div
              class="widget-box"
              draggable={true}
              onDragStart={(e) =>
                e.dataTransfer.setData('widget-index', index.toString())
              }
              onClick={() => this.openWidget(index)}
              style={{
                backgroundImage: `url(${widget.img})`,
                backgroundSize: 'cover',
                backgroundPosition: 'center',
              }}
            ></div>
          ))}
        </div>

        <div
          class="dustbin"
          onDragOver={(e) => e.preventDefault()}
          onDrop={(e) => {
            const index = parseInt(e.dataTransfer.getData('widget-index'));
            this.removeWidget(index);
          }}
        >
          Drop Here to Delete
        </div>

        {this.activeWidget && (
          <div class="modal">
            <div class="modal-content">
              <span class="close" onClick={() => this.closeWidget()}>
                &times;
              </span>

              {this.activeWidget.type === 'calendar' && (
                <div class="calendar-box">
                  <h2>Calendar Widget</h2>
                  <p>Today's Date: {new Date().toDateString()}</p>
                </div>
              )}

              {this.activeWidget.type === 'todo' && <todo-widget></todo-widget>}

              {this.activeWidget.type === 'calendar' && (
                <div class="calendar-box">
                  <h2>Calendar Widget</h2>

                  <div class="calendar-controls">
                    <button onClick={() => this.changeMonth(-1)}>P</button>
                    <h3>{this.monthNames[this.currentMonth]} {this.currentYear}</h3>
                    <button onClick={() => this.changeMonth(1)}>N</button>
                  </div>

                  <div class="calendar-grid">
                    {this.weekDays.map(day => (
                      <div class="calendar-day-header">{day}</div>
                    ))}

                    {this.getDaysInMonth(this.currentMonth, this.currentYear).map(day => (
                      <div class="calendar-day">{day > 0 ? day : ''}</div>
                    ))}
                  </div>
                </div>
              )}

            </div>
          </div>
        )}
      </div>
    );
  }
}
