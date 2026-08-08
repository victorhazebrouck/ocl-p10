import { Component, signal } from "@angular/core";
import { RouterLink } from "@angular/router";
import { HeaderFullComponent } from "@app/components/header-full/header-full.component";

interface Seller {
  name: string;
}

@Component({
  selector: "app-home-client-page",
  imports: [HeaderFullComponent, RouterLink],
  templateUrl: "./home-client.page.html",
  styleUrls: [],
})
export class HomeClientPage {
  sellers = signal<Seller[]>([{ name: "someSeller1" }, { name: "someSeller2" }]);

  conversations = signal<string[]>(["someSeller1", "someSeller2"]);
}
