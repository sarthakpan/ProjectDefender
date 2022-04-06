import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';

@Component({
  selector: 'app-admin-login',
  templateUrl: './admin-login.component.html',
  styleUrls: ['./admin-login.component.css']
})
export class AdminLoginComponent implements OnInit {

  constructor(private api: APIService, private gs: GlobalsService, private router: Router) { }

  ngOnInit(): void {
  }
  isInvalid = false
  submit(email: string, password: string) {
    // alert(email + ' ' + password);
    this.api.getLogin(email, password).subscribe(res => {

      this.gs.setUserData(res);
      console.log('logged in user ' + JSON.stringify(this.gs.getUserData()));
      this.router.navigateByUrl("/admindashboard")
    },
      error => {
        this.isInvalid = true
        console.log(error);

      })
  }
}
