import { formatDate } from '@angular/common';
import { Component, Input } from '@angular/core';
import { FormGroup, FormControl, Validators, FormArray } from '@angular/forms';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import * as $ from 'jquery'
import { Router } from '@angular/router';
import Swal from 'sweetalert2';


@Component({
  selector: 'app-scope-inputs',
  templateUrl: './scope-inputs.component.html',
  styleUrls: ['./scope-inputs.component.css']
})
export class ScopeInputsComponent {
  dropdowns: any;
  business: any;
  value: any;
  nav: any;
  selectedFiles: any;
  ngOnInit() {
  }
  constructor(private api: APIService, private gs: GlobalsService, private router: Router) {
    this.api.getDropdowns().subscribe(res => {
      this.dropdowns = res[0];
      // console.log(this.dropdowns);
    })
    this.api.getBusiness(this.gs.user.companyId).subscribe(res => {
      this.business = res[0];
      // console.log(this.business);
    })
    this.nav = this.router.getCurrentNavigation()
    this.value = this.nav?.extras.state ? this.nav.extras.state['scopeData'] : null
    // console.log(this.value);
    // console.log(this.value.transportation);
    
    if (this.value != null) {
      this.ScopeForm.patchValue({
        year: this.value['year'],
        dataset: this.value['dataset'],
        facilityName: this.value['facilityName'],
        stationaryCombustion: {
          // facilityId: this.value.stationaryCombustion['facilityId'],
          customEF: this.value.stationaryCombustion['customEF'],
          fuel: this.value.stationaryCombustion['fuel'],
          amtFuel: this.value.stationaryCombustion['amtFuel'],
          units: this.value.stationaryCombustion['units'],
        },
        mobileCombustion: {
          description: this.value.mobileCombustion['description'],
          // facilityId: this.value.mobileCombustion['facilityId'],
          actType: this.value.mobileCombustion['actType'],
          fuelSource: this.value.mobileCombustion['fuelSource'],
          vehicleType: this.value.mobileCombustion['vehicleType'],
          actAmt: this.value.mobileCombustion['actAmt'],
          unit: this.value.mobileCombustion['unit'],
        },
        refrigerants: {
          // facilityId: this.value.refrigerants['facilityId'],
          typeACandRefEquip: this.value.refrigerants['typeACandRefEquip'],
          refUsed: this.value.refrigerants['refUsed'],
          refInvtryBgnYear: this.value.refrigerants['refInvtryBgnYear'],
          refInvtryEndYear: this.value.refrigerants['refInvtryEndYear'],
          refPurchased: this.value.refrigerants['refPurchased'],
          refReturnedByUsers: this.value.refrigerants['refReturnedByUsers'],
          refReturnedRecycling: this.value.refrigerants['refReturnedRecycling'],
          refChargedEquipment: this.value.refrigerants['refChargedEquipment'],
          refDelivered: this.value.refrigerants['refDelivered'],
          refReturnedProducers: this.value.refrigerants['refReturnedProducers'],
          refSentRecycling: this.value.refrigerants['refSentRecycling'],
          refSentDestruction: this.value.refrigerants['refSentDestruction'],
          nameplateCap: this.value.refrigerants['nameplateCap'],
          particalCharge: this.value.refrigerants['particalCharge'],
          fullCharge: this.value.refrigerants['fullCharge']
        },
        purchasedElectricity: {
          // facilityId: this.value.purchasedElectricity['facilityId'],
          amtElecConsumption: this.value.purchasedElectricity['amtElecConsumption'],
          units: this.value.purchasedElectricity['units'],
          calcAppr: this.value.purchasedElectricity['calcAppr'],
          typeEF: this.value.purchasedElectricity['typeEF'],
          customEF: this.value.purchasedElectricity['customEF']
        },
        // transportation: {
          // items: this.value.transportation
          // description: this.value.transportation['description'],
          // category: this.value.transportation['category'],
          // efDataset: this.value.transportation['efDataset'],
          // modeTransport: this.value.transportation['modeTransport'],
          // activityType: this.value.transportation['activityType'],
          // vehicleType: this.value.transportation['vehicleType'],
          // amtActType: this.value.transportation['amtActType'],
          // unit: this.value.transportation['unit']
        // }
      })
      // this.items.patchValue(this.value.transportation);
      // this.addItems();
      this.addItemsFromEdit(this.value.transportation);
    }
  }
  ngAfterViewInit() {

    var current_fs: JQuery<HTMLElement>, next_fs: JQuery<HTMLElement>, previous_fs: JQuery<HTMLElement>; //fieldsets
    var opacity;
    var current = 1;
    var steps = $("fieldset").length;

    setProgressBar(current);

    $(".next").click(function () {

      current_fs = $(this).parent();
      next_fs = $(this).parent().next();

      //Add Class Active
      $("#progressbar li").eq($("fieldset").index(next_fs)).addClass("active");

      //show the next fieldset
      next_fs.show();
      //hide the current fieldset with style
      current_fs.animate({ opacity: 0 }, {
        step: function (now) {
          // for making fielset appear animation
          opacity = 1 - now;

          current_fs.css({
            'display': 'none',
            'position': 'relative'
          });
          next_fs.css({ 'opacity': opacity });
        },
        duration: 500
      });
      setProgressBar(++current);
    });

    $(".previous").click(function () {

      current_fs = $(this).parent();
      previous_fs = $(this).parent().prev();

      //Remove class active
      $("#progressbar li").eq($("fieldset").index(current_fs)).removeClass("active");

      //show the previous fieldset
      previous_fs.show();

      //hide the current fieldset with style
      current_fs.animate({ opacity: 0 }, {
        step: function (now) {
          // for making fielset appear animation
          opacity = 1 - now;

          current_fs.css({
            'display': 'none',
            'position': 'relative'
          });
          previous_fs.css({ 'opacity': opacity });
        },
        duration: 500
      });
      setProgressBar(--current);
    });

    function setProgressBar(curStep: number) {
      var percent = (100 / steps) * curStep;
      percent = parseInt(percent.toFixed());
      $(".progress-bar")
        .css("width", percent + "%")
    }

    $(".submit").click(function () {
      return false;
    })

  }

  ScopeForm = new FormGroup({
    year: new FormControl(""),
    dataset: new FormControl(""),
    facilityName: new FormControl(),
    stationaryCombustion: new FormGroup({
      // facilityId: new FormControl(),
      customEF: new FormControl(false),
      fuel: new FormControl(),
      amtFuel: new FormControl(),
      units: new FormControl(),
    }),
    mobileCombustion: new FormGroup({
      description: new FormControl(),
      // facilityId: new FormControl(),
      actType: new FormControl(),
      fuelSource: new FormControl(),
      vehicleType: new FormControl(),
      actAmt: new FormControl(),
      unit: new FormControl(),
    }),
    refrigerants: new FormGroup({
      // facilityId: new FormControl(),
      typeACandRefEquip: new FormControl(),
      refUsed: new FormControl(),
      refInvtryBgnYear: new FormControl(),
      refInvtryEndYear: new FormControl(),
      refPurchased: new FormControl(),
      refReturnedByUsers: new FormControl(),
      refReturnedRecycling: new FormControl(),
      refChargedEquipment: new FormControl(),
      refDelivered: new FormControl(),
      refReturnedProducers: new FormControl(),
      refSentRecycling: new FormControl(),
      refSentDestruction: new FormControl(),
      nameplateCap: new FormControl(),
      particalCharge: new FormControl(),
      fullCharge: new FormControl()
    }),
    purchasedElectricity: new FormGroup({
      // facilityId: new FormControl(),
      amtElecConsumption: new FormControl(),
      units: new FormControl(),
      calcAppr: new FormControl(),
      typeEF: new FormControl(),
      customEF: new FormControl()
    }),
    // transportation: new FormGroup({
    //   description: new FormControl(),
    //   category: new FormControl(),
    //   efDataset: new FormControl(),
    //   modeTransport: new FormControl(),
    //   activityType: new FormControl(),
    //   vehicleType: new FormControl(),
    //   amtActType: new FormControl(),
    //   unit: new FormControl(),
    // }),
    transportation: new FormGroup({
      items: new FormArray([
        new FormGroup({
          description: new FormControl(),
          category: new FormControl(),
          efDataset: new FormControl(""),
          modeTransport: new FormControl(),
          activityType: new FormControl(),
          vehicleType: new FormControl(),
          amtActType: new FormControl(),
          amtRyc: new FormControl(),
          amtLfl: new FormControl(),
          amtComb: new FormControl(),
          amtComp: new FormControl(),
          amtADd: new FormControl(),
          amtADw: new FormControl(),
          unit: new FormControl(),
        })
      ]),
    }),
  })
  get items(): FormArray {
    return this.ScopeForm.get('transportation.items') as FormArray;
  }
  addItems() {
    // console.log(this.items);
    
    const transpGroup= new FormGroup({
      description: new FormControl(),
      category: new FormControl(),
      efDataset: new FormControl(""),
      modeTransport: new FormControl(),
      activityType: new FormControl(),
      vehicleType: new FormControl(),
      amtActType: new FormControl(),
      amtRyc: new FormControl(),
      amtLfl: new FormControl(),
      amtComb: new FormControl(),
      amtComp: new FormControl(),
      amtADd: new FormControl(),
      amtADw: new FormControl(),
      unit: new FormControl(),
    })
    this.items.push(transpGroup);
  }

  addItemsFromEdit(data:any) {
    // console.log(this.items);

    data.forEach((element: { [key: string]: any; }) => {
      const transpGroup = new FormGroup({
        description: new FormControl(),
        category: new FormControl(),
        efDataset: new FormControl(""),
        modeTransport: new FormControl(),
        activityType: new FormControl(),
        vehicleType: new FormControl(),
        amtActType: new FormControl(),
        amtRyc: new FormControl(),
        amtLfl: new FormControl(),
        amtComb: new FormControl(),
        amtComp: new FormControl(),
        amtADd: new FormControl(),
        amtADw: new FormControl(),
        unit: new FormControl(),
      })
      // console.log(element);
      
      transpGroup.patchValue(element);
      this.items.push(transpGroup);
    });
    // console.log(this.items);
    
    this.items.removeAt(0);
  }

  deleteItems(index: number) {
    if (this.items.length !== 1) {
      this.items.removeAt(index);
    }
  }
  submit() {
    const body = this.ScopeForm.value;
    const item = this.ScopeForm.value['transportation']['items'];
    delete body['transportation.items'];
    body['transportation'] = item;
    if (this.value == null) {
      body["userId"] = this.gs.user.id
      body["nameOfCreator"] = this.gs.user.name
      body["companyId"] = this.gs.user.companyId
      body["parentCompanyName"] = this.gs.user.parentCompanyName
      body["timestamp"] = formatDate(new Date(), 'dd-MM-yyyy hh:mm:ss a', 'en-US', '+0530');
      body["status"] = "Open"
      body["message"] = ""
      // body["facilityId"] = this.business.facilityInformation.find((each: { name: any; }) => each.name === body.stationaryCombustion.facilityId)
      // console.log(this.business.facilityInformation.find((each: any) => each.facilityID === body.stationaryCombustion.facilityId).id);
      // console.log(body.stationaryCombustion.facilityId);
      // this.business.facilityInformation.find((each: any) => {console.log(each.facilityID)});


      console.log(JSON.stringify(body));
      this.api.postScopeUserData(body).subscribe((res: any) => { }, (error: any) => console.log(error));
    }
    else {
      body["userId"] = this.value['userId']
      body["nameOfCreator"] = this.value['nameOfCreator']
      body["companyId"] = this.value['companyId']
      body["parentCompanyName"] = this.value['parentCompanyName']
      body["timestamp"] = this.value['timestamp']
      body["status"] = "Open"
      body["message"] = this.value['message']
      console.log(JSON.stringify(body));
      this.api.putScopeUserDataUpdate(this.value['id'], body).subscribe((res: any) => { }, (error: any) => console.log(error));
    }
  }
  selectFile(event: any) {
    const file = event.target.files.item(0);

    if (file) {
      var size = event.target.files[0].size;
      if (size > 1000000000) {
        alert("size must not exceeds 1 MB");
      }
      else {
        this.selectedFiles = event.target.files;
        // alert(this.selectedFiles.item(0));

      }
    } else {
      alert('invalid format!');
    }

  }
  upload() {
    const body = {
      "userId": this.gs.user.id,
      "nameOfCreator": this.gs.user.name,
      "companyId": this.gs.user.companyId,
      "parentCompanyName": this.gs.user.parentCompanyName,
      "timestamp": formatDate(new Date(), 'dd-MM-yyyy hh:mm:ss a', 'en-US', '+0530'),
      "status": "Open",
      "message": ""
    }
    this.api.postFileUpload(body, this.selectedFiles.item(0)).subscribe(res => {
      this.router.navigateByUrl("/approvals")
    }, error => {
      Swal.fire({
        icon: 'error',
        title: 'Oops...',
        text: 'Invalid Inputs!',
      })
    });
  }
}
