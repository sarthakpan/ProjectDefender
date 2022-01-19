import { Component, Injectable, OnInit } from '@angular/core';
import { FormGroup, FormControl } from '@angular/forms';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-facility-info',
  templateUrl: './facility-info.component.html',
  styleUrls: ['./facility-info.component.css']
})

export class FacilityInfoComponent implements OnInit {
  dropdowns: any;
  FacilityForm = new FormGroup({
    facilityID: new FormControl(""),
    facilityInfo: new FormControl(""),
    locationCity: new FormControl(""),
    locationCountry: new FormControl(""),
    gridRegion: new FormControl("")
  })

  constructor(private api: APIService, private gs: GlobalsService) { }
  ngOnInit(): void {
    this.api.getDropdowns().subscribe(res => {
      this.dropdowns = res[0];
    })

  }
  submit() {
    const body = this.FacilityForm.value
    this.api.putBusinessFacilityData(this.gs.user.companyId, body).subscribe(res => {
      Swal.fire(
        'Inserted',
        'Facility added Successfully!',
        'success'
      )
    },
      error => {
        console.log(error);

      })

  }


}
