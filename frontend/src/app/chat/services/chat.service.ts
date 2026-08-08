import { Injectable, inject } from "@angular/core";
import { HttpClient } from "@angular/common/http";
import { Observable } from "rxjs";
import { Chat } from "../models/chat.model";
import { ChatWithMessagesAndUser } from "../models/chat-with-message-and-user.model";



export interface ChatCreateDto {
  firstMessage: string;
}

export interface ChatMessageCreateDto {
  content: string;
}

@Injectable({
  providedIn: "root",
})
export class ChatService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = "/api/chats";

  getAllChats(): Observable<Chat[]> {
    return this.http.get<Chat[]>(this.apiUrl);
  }

  createChat(firstMessage: string): Observable<Chat> {
    const body: ChatCreateDto = {
      firstMessage,
    };
    return this.http.post<Chat>(this.apiUrl, body);
  }

  getChat(id: number): Observable<ChatWithMessagesAndUser> {
    const url = `${this.apiUrl}/${id}`;
    return this.http.get<ChatWithMessagesAndUser>(url);
  }

  sendMessage(id: number, content: string): Observable<ChatWithMessagesAndUser> {
    const body: ChatMessageCreateDto = {
      content,
    };
    const url = `${this.apiUrl}/${id}`;
    return this.http.post<ChatWithMessagesAndUser>(url, body);
  }
}
