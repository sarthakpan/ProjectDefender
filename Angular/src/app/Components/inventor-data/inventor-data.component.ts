import { Component, OnInit } from '@angular/core';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-inventor-data',
  templateUrl: './inventor-data.component.html',
  styleUrls: ['./inventor-data.component.css']
})
export class InventorDataComponent implements OnInit {


  constructor(private api: APIService, private gs: GlobalsService) { }

  ngOnInit(): void {

  }
  submit(inventoryyear: string, sdate: string, edate: String, exclusions: String) {
    const body = {
      "inventoryYear": inventoryyear,
      "startDate": sdate,
      "endDate": edate,
      "exclusions": exclusions
    }
    this.api.putBusinessInventoryData(this.gs.user.companyId, body).subscribe(res => {
      Swal.fire(
        'Inserted',
        'Inventory added Successfully!',
        'success'
      )
    },
      error => {
        console.log(error);

      })
  }


}
