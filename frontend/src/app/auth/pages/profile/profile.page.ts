import { Component, inject, model } from "@angular/core";
import { HeaderFullComponent } from "@app/components/header-full/header-full.component";
import { TextInputComponent } from "@app/components/ui/text-input/text-input.component";
import { ScrollComponent } from "@app/components/ui/scroll/scroll.component";
import { ButtonComponent } from "@app/components/ui/button/button.component";
import { ThreePartsLayout } from "@app/components/layouts/three-parts-layout/three-parts.layout";

import { AuthService } from "@app/auth/services/auth.service";
import { take } from "rxjs";

@Component({
  selector: "app-profile-page",
  imports: [
    HeaderFullComponent,
    TextInputComponent,
    ScrollComponent,
    ButtonComponent,
    ThreePartsLayout,
  ],
  templateUrl: "./profile.page.html",
  styleUrls: [],
})
export class ProfilePage {
  private readonly authService = inject(AuthService);

  protected username = model("");
  protected email = model("");
  protected password = model("");

  constructor() {
    this.refreshUser();
  }

  protected onClick() {
    if (this.password()) {
      this.changePassword();
    }
    this.changeUsername();
    this.changeEmail();
  }

  private changeUsername() {
    this.authService
      .setUsername(this.username())
      .pipe(take(1))
      .subscribe({
        next: () => this.refreshUser(),
        error: console.error,
      });
  }

  private changeEmail() {
    this.authService
      .setEmail(this.email())
      .pipe(take(1))
      .subscribe({
        next: () => this.refreshUser(),
        error: console.error,
      });
  }

  private changePassword() {
    this.authService
      .setPassword(this.password())
      .pipe(take(1))
      .subscribe({
        next: () => this.password.set(""),
        error: console.error,
      });
  }

  private refreshUser() {
    this.authService
      .getProfile()
      .pipe(take(1))
      .subscribe({
        next: (p) => {
          console.log(p);
          this.username.set(p.username);
          this.email.set(p.email);
        },
        error: console.error,
      });
  }
}
