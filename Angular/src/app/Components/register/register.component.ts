import { Component, OnInit } from '@angular/core';
import { FormControl, FormGroup } from '@angular/forms';
import { Router } from '@angular/router';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css']
})
export class RegisterComponent implements OnInit {

  constructor(private api: APIService, private router: Router, private gs:GlobalsService) { }

  company: any
  isInvalidEmail = false
  ngOnInit(): void {
    this.api.getCompany().subscribe(res => {
      this.company = res;
    })
  }


  RegisterForm = new FormGroup({
    companyName: new FormControl(),
    emailId: new FormControl(),
    phoneNumber: new FormControl(),
    password: new FormControl(),
    cpassword: new FormControl(),
    role: new FormControl(),
    name: new FormControl(),
  })

  submit() {
    const companyId = this.company.find((each: { name: any; }) => each.name === this.RegisterForm.value.companyName).id
    const body = this.RegisterForm.value
    body['companyId'] = companyId
    console.log(body);
    this.api.postUser(body).subscribe(res => {
      this.gs.setUserData(res)
      this.router.navigateByUrl('/approvals')
    }, error => {
      if (error.error === 'emailid') {
        this.isInvalidEmail = true
        Swal.fire({
          icon: 'error',
          title: 'Oops...',
          text: 'Email Id already exists!',
        })
      }
    })
  }
}
