import type { Routes } from "@angular/router";
import { SignPage } from "./auth/pages/sign/sign.page";
import { NotFoundPage } from "./not-found/pages/not-found.page";
import { SigninPage } from "./auth/pages/signin/signin.page";
import { SignupPage } from "./auth/pages/signup/signup.page";
import { HomePage } from "./home/pages/home.page";
import { ProfilePage } from "./auth/pages/profile/profile.page";
import { authGuard } from "./auth/guards/auth.guard";
import { guestGuard } from "./auth/guards/guest.guard";
import { ChatHelperPage } from "./chat/pages/chat-helper.page";
import { ChatClientPage } from "./chat/pages/chat-client.page";

export const routes: Routes = [
  { path: "", component: HomePage, canActivate: [authGuard] },
  { path: "profile", component: ProfilePage, canActivate: [authGuard] },

  { path: "chat-client", component: ChatClientPage, canActivate: [authGuard] },
  { path: "chat-helper", component: ChatHelperPage, canActivate: [authGuard] },

  { path: "sign", component: SignPage, canActivate: [guestGuard] },
  { path: "signin", component: SigninPage, canActivate: [guestGuard] },
  { path: "signup", component: SignupPage, canActivate: [guestGuard] },

  { path: "not-found", component: NotFoundPage },
  { path: "**", redirectTo: "not-found" },
];
