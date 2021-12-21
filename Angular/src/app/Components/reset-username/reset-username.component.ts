import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-reset-username',
  templateUrl: './reset-username.component.html',
  styleUrls: ['./reset-username.component.css']
})
export class ResetUsernameComponent implements OnInit {

  constructor(private router: Router) { }

  ngOnInit(): void {
  }
  otpCounter: number = 0
  isInvalidOtp: boolean = false
  reset(otp: string, username: string) {
    if (this.otpCounter < 3) {
      if (otp == '333333') { alert(otp + ' ' + username); }
      else { this.otpCounter += 1; this.isInvalidOtp = true; }
    }
    else {
      alert("Too Many Tries!")
      this.router.navigateByUrl('/login')
    }
  }
}
