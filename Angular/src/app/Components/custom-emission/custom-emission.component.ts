import { Component, OnInit } from '@angular/core';
import { FormGroup, FormControl } from '@angular/forms';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-custom-emission',
  templateUrl: './custom-emission.component.html',
  styleUrls: ['./custom-emission.component.css']
})
export class CustomEmissionComponent implements OnInit {
  dropdowns: any;

  constructor(private api: APIService, private gs: GlobalsService) { }
  CustomEfForm = new FormGroup({
    name: new FormControl(),
    facilscopeityInfo: new FormControl(),
    activityType: new FormControl(),
    source: new FormControl(),
    fossilCo2: new FormControl("0"),
    ch4: new FormControl("0"),
    n2o: new FormControl("0"),
    biofuelCo2: new FormControl("0"),
    co2e: new FormControl("0"),
    numeratorUnit: new FormControl(),
    denominatorUnit: new FormControl(),
    notes: new FormControl("")
  })
  ngOnInit(): void {
    this.api.getDropdowns().subscribe(res => {
      this.dropdowns = res[0];
    })
  }
  submit() {
    const body = this.CustomEfForm.value
    this.api.putBusinessCustomEfData(this.gs.user.companyId, body).subscribe(res => {
      Swal.fire(
        'Inserted',
        'Custom Emission Factor added Successfully!',
        'success'
      )
    },
      error => {
        console.log(error);

      })
  }
}


