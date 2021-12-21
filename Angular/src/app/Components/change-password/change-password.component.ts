import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-change-password',
  templateUrl: './change-password.component.html',
  styleUrls: ['./change-password.component.css']
})
export class ChangePasswordComponent implements OnInit {

  constructor(private router: Router) { }
  isPasswordMatched = false

  ngOnInit(): void {
  }
  submit(oldpassword: string, newpassword: string, confirmpassword: string) {
    if (confirmpassword != newpassword) {
      this.isPasswordMatched = true
    }
    else {
      alert(oldpassword + ' ' + newpassword + ' ' + confirmpassword);
      // this.router.navigateByUrl('/logout')
    }

  }
}



