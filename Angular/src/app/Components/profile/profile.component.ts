import { Component, OnInit } from '@angular/core';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-profile',
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.css']
})
export class ProfileComponent implements OnInit {

  constructor(private gs: GlobalsService, private api: APIService) { }

  ngOnInit(): void {
  }
  userData = this.gs.getUserData()
  submit(name: string, phno: string) {
    const body = { emailId: this.gs.user.emailId, "name": name, "phno": phno }
    this.api.putUpdateUser(body).subscribe(res => { Swal.fire("Success", "Details Updated!") }, error => {
      Swal.fire("Error!", "Update Failed!"); console.log(error);
    })
  }
}
