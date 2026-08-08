import { Component, OnInit, inject } from "@angular/core";
import { CommonModule } from "@angular/common";
import { FormsModule } from "@angular/forms";
import { ChatService } from "@app/chat/services/chat.service";
import { Chat } from "../models/chat.model";
import { ChatWithMessagesAndUser } from "../models/chat-with-message-and-user.model";

@Component({
  selector: "app-chat-component",
  imports: [CommonModule, FormsModule],
  templateUrl: "./chat.component.html",
})
export class ChatComponent implements OnInit {
  private readonly chatService = inject(ChatService);

  chats: Chat[] = [];
  selectedChat?: ChatWithMessagesAndUser;

  firstMessage = "";
  message = "";

  loading = false;
  error = "";

  ngOnInit(): void {
    this.loadChats();
  }

  loadChats(): void {
    this.loading = true;
    this.error = "";

    this.chatService.getAllChats().subscribe({
      next: (chats) => {
        this.chats = chats;
        this.loading = false;
      },

      error: () => {
        this.error = "Failed to load chats";
        this.loading = false;
      },
    });
  }

  createChat(): void {
    const firstMessage = this.firstMessage.trim();

    if (!firstMessage) {
      return;
    }

    this.chatService.createChat(firstMessage).subscribe({
      next: (chat) => {
        this.firstMessage = "";

        // Reload the list after creating the chat.
        this.loadChats();

        // Also immediately load the complete chat.
        this.openChat(chat.id);
      },

      error: () => {
        this.error = "Failed to create chat";
      },
    });
  }

  openChat(id: number): void {
    this.chatService.getChat(id).subscribe({
      next: (chat) => {
        this.selectedChat = chat;
      },

      error: () => {
        this.error = "Failed to load chat";
      },
    });
  }

  sendMessage(): void {
    const content = this.message.trim();

    if (!this.selectedChat) {
      return;
    }

    if (!content) {
      return;
    }

    const chatId = this.selectedChat.id;

    this.chatService.sendMessage(chatId, content).subscribe({
      next: (chat) => {
        this.selectedChat = chat;
        this.message = "";
      },
      error: () => {
        this.error = "Failed to send message";
      },
    });
  }
}
