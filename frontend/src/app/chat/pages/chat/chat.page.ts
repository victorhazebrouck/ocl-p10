import { Component, computed, inject } from "@angular/core";
import { HeaderFullComponent } from "@app/components/header-full/header-full.component";
import { ChatListComponent } from "../../components/chat-list/chat-list.component";
import { ButtonComponent } from "@app/components/ui/button/button.component";
import { AuthService } from "@app/auth/services/auth.service";
import { rxResource } from "@angular/core/rxjs-interop";
import { ChatService } from "@app/chat/services/chat.service";
import { Router } from "@angular/router";

@Component({
  selector: "app-chat",
  imports: [HeaderFullComponent, ChatListComponent, ButtonComponent],
  templateUrl: "./chat.page.html",
})
export class ChatPage {
  private readonly authService = inject(AuthService);
  private readonly chatService = inject(ChatService);
  private readonly router = inject(Router);

  profile = rxResource({
    stream: () => this.authService.getProfile(),
  });
  role = computed(() => this.profile.value()?.role);

  async newChat() {
    this.chatService.createChat("").subscribe({
      next: (chat) => this.router.navigate(["chat", chat.id]),
      error: (err) => console.error(err),
    });
  }
}
