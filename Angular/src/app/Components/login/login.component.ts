import { Component, OnInit } from '@angular/core';
import { APIService } from 'src/app/Services/api.services';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {

  constructor(private api: APIService) { }

  ngOnInit(): void {
    this.api.getUsers().subscribe(data => {
     console.log(data);
     
    })
  }
  submit(email:string,password:string){
    alert(email+' '+password);
  }
}
