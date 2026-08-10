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

  getAllChats(): Observable<Chat[]> {
    return this.http.get<Chat[]>("/api/chats");
  }

  createChat(firstMessage: string): Observable<Chat> {
    const body: ChatCreateDto = { firstMessage };
    return this.http.post<Chat>("/api/chats", body);
  }

  getChat(id: number): Observable<ChatWithMessagesAndUser> {
    return this.http.get<ChatWithMessagesAndUser>(`/api/chats/${id}`);
  }

  sendMessage(id: number, content: string): Observable<ChatWithMessagesAndUser> {
    const body: ChatMessageCreateDto = { content };
    return this.http.post<ChatWithMessagesAndUser>(`/api/chats/${id}`, body);
  }

  archiveChat(id: number): Observable<void> {
    return this.http.delete<void>(`/api/chats/${id}`);
  }
}
