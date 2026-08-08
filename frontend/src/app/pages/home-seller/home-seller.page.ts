import { Component, signal } from "@angular/core";
import { RouterLink } from "@angular/router";
import { HeaderFullComponent } from "@app/components/header-full/header-full.component";

@Component({
  selector: "app-home-seller-page",
  imports: [HeaderFullComponent, RouterLink],
  templateUrl: "./home-seller.page.html",
  styleUrls: [],
})
export class HomeSellerPage {
  conversations = signal<string[]>(["someClient1", "someClient2"]);
}
