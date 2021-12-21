import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-reset-password',
  templateUrl: './reset-password.component.html',
  styleUrls: ['./reset-password.component.css']
})
export class ResetPasswordComponent implements OnInit {

  constructor(private router: Router) { }

  ngOnInit(): void {
  }
  otpCounter: number = 0
  isInvalidOtp: boolean = false
  reset(otp: string, newpassword: string, confirmpassword: string) {
    if (this.otpCounter < 3) {
      if (otp == '333333') { alert(otp + ' ' + newpassword + ' ' + confirmpassword); }
      else { this.otpCounter += 1; this.isInvalidOtp = true; }
    }
    else {
      alert("Too Many Tries!")
      this.router.navigateByUrl('/login')
    }
  }
}
