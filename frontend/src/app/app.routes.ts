import type { Routes } from "@angular/router";
import { SignPage } from "./auth/pages/sign/sign.page";
import { NotFoundPage } from "./pages/not-found/not-found.page";
import { SigninPage } from "./auth/pages/signin/signin.page";
import { SignupPage } from "./auth/pages/signup/signup.page";
import { HomePage } from "./pages/home/home.page";
import { ProfilePage } from "./auth/pages/profile/profile.page";
import { authGuard } from "./auth/guards/auth.guard";
import { guestGuard } from "./auth/guards/guest.guard";
import { HomeSellerPage } from "./pages/home-seller/home-seller.page";
import { HomeClientPage } from "./pages/home-client/home-client.page";
import { MessagesPage } from "./pages/messages(id)/messages.page";

export const routes: Routes = [
  { path: "", component: HomePage, canActivate: [authGuard] },
  { path: "client", component: HomeClientPage, canActivate: [authGuard] },
  { path: "seller", component: HomeSellerPage, canActivate: [authGuard] },
  { path: "profile", component: ProfilePage, canActivate: [authGuard] },

  { path: "messages/:id", component: MessagesPage, canActivate: [authGuard] },

  { path: "sign", component: SignPage, canActivate: [guestGuard] },
  { path: "signin", component: SigninPage, canActivate: [guestGuard] },
  { path: "signup", component: SignupPage, canActivate: [guestGuard] },

  { path: "not-found", component: NotFoundPage },
  { path: "**", redirectTo: "not-found" },
];
