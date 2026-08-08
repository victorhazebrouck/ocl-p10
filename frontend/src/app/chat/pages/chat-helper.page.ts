import { Component } from "@angular/core";
import { HeaderFullComponent } from "@app/components/header-full/header-full.component";
import { ChatComponent } from "../components/chat.component";

@Component({
  selector: "app-chat-client",
  imports: [HeaderFullComponent, ChatComponent],
  templateUrl: "./chat-helper.page.html",
  styleUrls: [],
})
export class ChatHelperPage {}
