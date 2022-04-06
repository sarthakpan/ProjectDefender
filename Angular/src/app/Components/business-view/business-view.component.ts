import { Component, OnInit } from '@angular/core';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-business-view',
  templateUrl: './business-view.component.html',
  styleUrls: ['./business-view.component.css']
})
export class BusinessViewComponent implements OnInit {
  business: any
  constructor(private api: APIService, private gs: GlobalsService) { }

  ngOnInit(): void {
    this.api.getBusiness(this.gs.user.companyId).subscribe(res => { this.business = res[0] })
  }
  onDelete(id: string, url: string) {
    Swal.fire({
      title: 'Are you sure?',
      text: "You won't be able to revert this!",
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#3085d6',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Yes, delete it!'
    }).then((result) => {
      if (result.isConfirmed) {
        this.api.deleteBusiness(url, this.gs.user.companyId, id).subscribe(res => {
          Swal.fire(
            'Deleted!',
            'Your file has been deleted.',
            'success'
          );
          location.reload();
        }, error => {
          console.log(error);
          Swal.fire(
            'Failed!',
            'Delete failed.',
            'error'
          )
        })

      }
    })
  }
}
