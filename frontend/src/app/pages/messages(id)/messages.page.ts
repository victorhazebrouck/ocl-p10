import { Component, inject, signal } from "@angular/core";

import { ActivatedRoute, RouterLink } from "@angular/router";
import { HeaderFullComponent } from "@app/components/header-full/header-full.component";

@Component({
  selector: "app-messages-page",
  imports: [HeaderFullComponent, RouterLink],
  templateUrl: "./messages.page.html",
  styleUrls: [],
})
export class MessagesPage {
  route = inject(ActivatedRoute);
  id = signal("");
  messages = signal<string[]>([]);
  newMessage = signal("");

  constructor() {
    this.route.paramMap.subscribe((params) => {
      this.id.set(params.get("id") ?? "");
    });
  }

  addMessage() {
    const message = this.newMessage().trim();
    if (!message) return;
    this.messages.update((messages) => [...messages, message]);
    this.newMessage.set("");
  }
}
