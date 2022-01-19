import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { APIService } from 'src/app/Services/api.services';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-forget-password',
  templateUrl: './forget-password.component.html',
  styleUrls: ['./forget-password.component.css']
})
export class ForgetPasswordComponent implements OnInit {

  constructor(private router: Router, private api: APIService) { }

  ngOnInit(): void {
  }
  isInvalid = false;
  timerInterval: any
  confirm(email: string) {
    Swal.fire({
      title: 'Alert',
      html: "Validating your email " + email,
      timer: 5000,
      timerProgressBar: true,
      didOpen: () => {
        Swal.showLoading(),
          this.api.getValidateEmail(email).subscribe(res => {
            this.router.navigateByUrl('/resetpassword', { state: { "Otp": res['Otp'], "emailId": email } });
            Swal.fire('OTP', 'Otp is sent to ' + email)
          }, error => { this.isInvalid = true })
      },
      willClose: () => {
        clearInterval(this.timerInterval)
      }
    })

  }

}
