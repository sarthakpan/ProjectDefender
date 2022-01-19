import { Component, OnInit } from '@angular/core';
import { GlobalsService } from 'src/app/Services/globals.service';
import { Users } from 'src/app/Services/interface';

@Component({
  selector: 'app-header',
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.css']
})
export class HeaderComponent implements OnInit {

  constructor(private gs: GlobalsService) { }

  ngOnInit(): void {
  }
  logout() {
    this.gs.clearUserData();
  }
  isApprover(): boolean {
    if (this.gs.user.role === 'Approver') {
      return true;
    }
    else
      return false;
  }

  isLoggedin(): boolean {
    if (this.gs.getUserData()) {
      return true;
    }
    else
      return false;
  }
}
