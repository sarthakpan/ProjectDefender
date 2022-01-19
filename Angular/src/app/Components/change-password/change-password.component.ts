import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-change-password',
  templateUrl: './change-password.component.html',
  styleUrls: ['./change-password.component.css']
})
export class ChangePasswordComponent implements OnInit {

  constructor(private router: Router, private api: APIService, private gs: GlobalsService) { }
  isPasswordMatched = false
  isCurrentMatched = false
  ngOnInit(): void {
  }
  submit(oldpassword: string, newpassword: string, confirmpassword: string) {
    if (confirmpassword != newpassword) {
      this.isPasswordMatched = true
    }
    else {
      const body = { 'oldpassword': oldpassword, 'newpassword': newpassword }
      this.api.putChangePassword(this.gs.user.emailId, body).subscribe(res => {
        // console.log(res);
        Swal.fire(
          'Password Changed Successfully!',
          'please login again with new password!',
          'success'
        ).then(() => {
          this.gs.clearUserData(), this.router.navigateByUrl('/login')
        })
      }, error => {
        this.isCurrentMatched=true
        // console.log(error);
      })
    }

  }
}



