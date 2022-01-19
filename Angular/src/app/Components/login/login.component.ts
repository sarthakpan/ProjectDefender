import { Component, Injectable, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})

export class LoginComponent implements OnInit {


  constructor(private api: APIService, private gs: GlobalsService, private router: Router) {
  }

  ngOnInit(): void {
    // this.api.getUsers().subscribe(data => {
    //   console.log(data);
    // })
  }
  isInvalid = false
  submit(email: string, password: string) {
    // alert(email + ' ' + password);
    this.api.getLogin(email, password).subscribe(res => {      

        this.gs.setUserData(res); 
        console.log('logged in user ' + JSON.stringify(this.gs.getUserData()));
      this.router.navigateByUrl("/scopeDashboard")
    },
      error=>{
        this.isInvalid=true
        console.log(error);
        
    })
  }


}
