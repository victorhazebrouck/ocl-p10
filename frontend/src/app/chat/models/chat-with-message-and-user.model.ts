import { User } from "@app/auth/models/user.model";
import { ChatMessage } from "./chat-message.model";

export interface ChatWithMessagesAndUser {
  id: number;
  client: User;
  helper: User;
  chats: ChatMessage[];
  isArchived: boolean;
}
