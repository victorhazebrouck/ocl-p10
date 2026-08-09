import { Component } from "@angular/core";
import { ChatComponent } from "@app/chat/components/chat/chat.component";
import { HeaderFullComponent } from "@app/components/header-full/header-full.component";

@Component({
  selector: "app-chat-client",
  imports: [HeaderFullComponent, ChatComponent],
  templateUrl: "./chat-id.page.html",
})
export class ChatIdPage {}
