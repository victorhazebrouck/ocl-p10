import { Id, ISOStringDate } from "@app/models/utils";

export interface User {
  id: Id;
  username: string;
  email: string;
  emailVerified: string;
  createdAt: ISOStringDate;
  updatedAt: ISOStringDate;
}
