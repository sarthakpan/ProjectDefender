import { ThrowStmt } from '@angular/compiler';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { APIService } from 'src/app/Services/api.services';
import Swal from 'sweetalert2';


@Component({
  selector: 'app-reset-password',
  templateUrl: './reset-password.component.html',
  styleUrls: ['./reset-password.component.css']
})
export class ResetPasswordComponent implements OnInit {

  constructor(private router: Router, private api: APIService) {
  }

  ngOnInit(): void {
    // this.route.queryParams.subscribe(params => {
    //   this.generatedOtp = String(+params['Otp']);
    // })
    console.log(this.generatedOtp);
  }
  nav = this.router.getCurrentNavigation()
  generatedOtp: string = this.nav?.extras.state ? this.nav.extras.state['Otp'] : 0
  emailId: string = this.nav?.extras.state ? this.nav.extras.state['emailId'] : ""
  otpCounter: number = 0
  isInvalidOtp: boolean = false
  reset(otp: string, newpassword: string, confirmpassword: string) {
    if (this.otpCounter < 3) {
      if (otp == this.generatedOtp) {
        if (newpassword == confirmpassword && newpassword.length >= 8) {
          this.api.putPasswordUpdate(this.emailId, newpassword).subscribe(res => {
            Swal.fire({
              icon: 'success',
              title: 'Password Changed Successfully',
              showConfirmButton: false,
              timer: 2000
            })
            this.router.navigateByUrl('/login')
          })
        }
      }
      else { this.otpCounter += 1; this.isInvalidOtp = true; }
    }
    else {
      Swal.fire({
        icon: 'error',
        title: 'Oops...',
        text: 'Too Many Tries!',
      })
      this.router.navigateByUrl('/login')
    }
  }
}
