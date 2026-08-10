import { Component, computed, DestroyRef, inject } from "@angular/core";
import { CommonModule } from "@angular/common";
import { ChatService } from "@app/chat/services/chat.service";
import { rxResource } from "@angular/core/rxjs-interop";
import { RouterLink } from "@angular/router";
import { ButtonComponent } from "@app/components/ui/button/button.component";

@Component({
  selector: "app-chat-list-component",
  imports: [CommonModule, RouterLink, ButtonComponent],
  templateUrl: "./chat-list.component.html",
})
export class ChatListComponent {
  private readonly chatService = inject(ChatService);
  private readonly destroyRef = inject(DestroyRef);

  chatResource = rxResource({
    stream: () => this.chatService.getAllChats(),
  });

  isInitialLoading = computed(() => this.chatResource.isLoading() && !this.chatResource.value());
  chats = computed(() => this.chatResource.value() || []);
  chatsActive = computed(() => this.chats().filter(e => !e.isArchived));
  chatsArchived = computed(() => this.chats().filter(e => e.isArchived));

  constructor() {
    const interval = setInterval(() => this.chatResource.reload(), 1000 * 5);
    this.destroyRef.onDestroy(() => clearInterval(interval));
  }
}
