import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-message-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './message-list.component.html',
  styleUrls: ['./message-list.component.css']
})
export class MessageListComponent {
  messages: any[] = [];
  loading = false;

  fetchMessages() {
    this.loading = true;
    fetch('http://localhost:8081/messages')
      .then(res => res.json())
      .then(data => {
        this.messages = data;
        this.loading = false;
      })
      .catch(() => this.loading = false);
  }
} 