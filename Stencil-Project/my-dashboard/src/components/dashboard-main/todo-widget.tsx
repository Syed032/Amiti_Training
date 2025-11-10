import { Component, h, State, Prop, Watch } from '@stencil/core';

@Component({
  tag: 'todo-widget',
  // styleUrl: 'todo-widget.css',
  shadow: true,
})
export class TodoWidget {
  @Prop() widgetId: string;
  @State() tasks: string[] = [];
  @State() newTask: string = '';

  private getStorageKey() {
    return `todoTasks_${this.widgetId}`;
  }

  @Watch('widgetId')
  watchIdChanged() {
    this.loadTasks(); // reload tasks when widget ID changes
  }

  componentWillLoad() {
    this.loadTasks();
  }

  loadTasks() {
    const saved = localStorage.getItem(this.getStorageKey());
    if (saved) {
      this.tasks = JSON.parse(saved);
    } else {
      this.tasks = []; // start empty if no data
    }
  }

  addTask() {
    if (this.newTask.trim() === '') return;
    this.tasks = [...this.tasks, this.newTask];
    this.newTask = '';
    localStorage.setItem(this.getStorageKey(), JSON.stringify(this.tasks));
  }

  clearTasks() {
    this.tasks = [];
    localStorage.removeItem(this.getStorageKey());
  }

  render() {
    return (
      <div class="todo-box">
        <h2>📝 To-Do List</h2>
        <input
          type="text"
          value={this.newTask}
          onInput={(e: any) => (this.newTask = e.target.value)}
          placeholder="Add a task..."
        />
        <button onClick={() => this.addTask()}>Add</button>
        <button class="clear" onClick={() => this.clearTasks()}>
          Clear All
        </button>

        <ul>
          {this.tasks.map((task) => (
            <li>{task}</li>
          ))}
        </ul>
      </div>
    );
  }
}
