import { Component, OnInit } from '@angular/core';
import { FormControl, FormGroup } from '@angular/forms';
import { Router } from '@angular/router';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import Swal from 'sweetalert2';
// import * as jquery from 'jquery';
declare let $: any;
@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css']
})
export class RegisterComponent implements OnInit {

  constructor(private api: APIService, private router: Router, private gs: GlobalsService) { }

  company: any
  isInvalidEmail = false
  temp: any
  ngOnInit(): void {
    this.api.getCompany().subscribe(res => {
      this.company = res;
    })
  }

  ngAfterViewInit() {
    // var value = $('span.select2-selection__rendered').text();
    // this.temp = value
    // alert(value)
    // $(document).ready(function () {
      $(".companyList-options").select2({
        tags: true,
        placeholder: "Company Name"
      });
    // });
  }



  RegisterForm = new FormGroup({
    companyName: new FormControl(),
    parentCompanyName: new FormControl(),
    emailId: new FormControl(),
    phoneNumber: new FormControl(),
    password: new FormControl(),
    cpassword: new FormControl(),
    role: new FormControl(),
    name: new FormControl(),
  })

  selectfn(){
    console.log("Here");
    
  }

  submit() {
    const companyName = $('span.select2-selection__rendered').text().trim() === 'Company Name' ? null : $('span.select2-selection__rendered').text().trim()
    let companyId = this.company.find((each: { name: any; }) => each.name === companyName)?.id
    const body = this.RegisterForm.value


    if (companyId == undefined) {
      this.api.postCompany({
        "name": companyName,
        "parentCompanyName": companyName
      }).subscribe((res: any) => {
        companyId = res['id'];
        body['companyName'] = companyName
        body['companyId'] = companyId
        body['parentCompanyName'] = companyName
        // console.log(body);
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

      })
    }
    else {
      const parentCompanyName = this.company.find((each: { name: any; }) => each.name === companyName).parentCompanyName
      body['companyId'] = companyId
      body['parentCompanyName'] = parentCompanyName
      body['companyName'] = companyName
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
}
