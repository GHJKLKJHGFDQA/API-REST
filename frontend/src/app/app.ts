import { Component, signal } from '@angular/core';
import { MessageListComponent } from './message-list.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [MessageListComponent],
  template: `<app-message-list></app-message-list>`
})
export class AppComponent {
  protected readonly title = signal('frontend');
}
