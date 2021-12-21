import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-forgetuser',
  templateUrl: './forget-user.component.html',
  styleUrls: ['./forget-user.component.css']
})
export class ForgetUserComponent implements OnInit {

  constructor() { }

  ngOnInit(): void {
  }
  isLinkSent: boolean = false
  confirm(email: string) {
    if (!this.isLinkSent) {
      alert("OTP is sent to " + email);
      this.isLinkSent = true;
    }
    else
    alert("Link already sent!");
  }
}
