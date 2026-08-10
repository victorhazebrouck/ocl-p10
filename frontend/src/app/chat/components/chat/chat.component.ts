import { Component, computed, DestroyRef, inject, signal } from "@angular/core";
import { rxResource } from "@angular/core/rxjs-interop";
import { ActivatedRoute } from "@angular/router";
import { ChatService } from "@app/chat/services/chat.service";
import { ButtonComponent } from "@app/components/ui/button/button.component";
import { TextareaComponent } from "@app/components/ui/textarea/textarea.component";

@Component({
  selector: "app-chat-component",
  imports: [TextareaComponent, ButtonComponent],
  templateUrl: "chat.component.html",
})
export class ChatComponent {
  private readonly route = inject(ActivatedRoute);
  private readonly chatService = inject(ChatService);
  private readonly destroyRef = inject(DestroyRef);

  chatResource = rxResource({
    params: () => ({ id: this.route.snapshot.paramMap.get("id") }),
    stream: ({ params }) => this.chatService.getChat(Number(params.id)),
  });
  messages = computed(() => this.chatResource.value()?.chats || []);
  messagesPopulated = computed(() =>
    this.messages().map((message) => ({ ...message, user: this.getUser(message.ownerId) })),
  );
  isInitialLoading = computed(() => this.chatResource.isLoading() && !this.chatResource.value());
  isArchived = computed(() => this.chatResource.value()?.isArchived);

  constructor() {
    const interval = setInterval(() => this.chatResource.reload(), 1000 * 5);
    this.destroyRef.onDestroy(() => clearInterval(interval));
  }

  getUser(id: number) {
    const chat = this.chatResource.value();
    if (chat?.client.id == id) {
      return chat.client;
    } else if (chat?.helper.id == id) {
      return chat.helper;
    }
    return undefined;
  }

  newMessageContent = signal("");

  sendMessage() {
    this.chatService
      .sendMessage(Number(this.route.snapshot.paramMap.get("id")), this.newMessageContent())
      .subscribe({
        next: () => {
          this.chatResource.reload();
          this.newMessageContent.set("");
        },
        error: (err) => console.log(err),
      });
  }

  archiveChat() {
    this.chatService.archiveChat(Number(this.route.snapshot.paramMap.get("id"))).subscribe({
      next: () => this.chatResource.reload(),
      error: (err) => console.error(err),
    });
  }
}
