import { formatDate } from '@angular/common';
import { Component, Input } from '@angular/core';
import { FormGroup, FormControl, Validators, FormArray } from '@angular/forms';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import * as $ from 'jquery'
import { Router } from '@angular/router';
import Swal from 'sweetalert2';
import { ReturnStatement } from '@angular/compiler';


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
      // console.log(this.value);

      // this.ScopeForm.patchValue({
      //   year: this.value['year'],
      //   dataset: this.value['dataset'],
      //   facilityName: this.value['facilityName'],
      //   stationaryCombustion: {
      //     customEF: this.value.stationaryCombustion['customEF'],
      //     fuel: this.value.stationaryCombustion['fuel'],
      //     amtFuel: this.value.stationaryCombustion['amtFuel'],
      //     units: this.value.stationaryCombustion['units'],
      //   },
      //   mobileCombustion: {
      //     description: this.value.mobileCombustion['description'],
      //     actType: this.value.mobileCombustion['actType'],
      //     fuelSource: this.value.mobileCombustion['fuelSource'],
      //     vehicleType: this.value.mobileCombustion['vehicleType'],
      //     actAmt: this.value.mobileCombustion['actAmt'],
      //     unit: this.value.mobileCombustion['unit'],
      //   },
      //   refrigerants: {
      //     typeACandRefEquip: this.value.refrigerants['typeACandRefEquip'],
      //     refUsed: this.value.refrigerants['refUsed'],
      //     refInvtryBgnYear: this.value.refrigerants['refInvtryBgnYear'],
      //     refInvtryEndYear: this.value.refrigerants['refInvtryEndYear'],
      //     refPurchased: this.value.refrigerants['refPurchased'],
      //     refReturnedByUsers: this.value.refrigerants['refReturnedByUsers'],
      //     refReturnedRecycling: this.value.refrigerants['refReturnedRecycling'],
      //     refChargedEquipment: this.value.refrigerants['refChargedEquipment'],
      //     refDelivered: this.value.refrigerants['refDelivered'],
      //     refReturnedProducers: this.value.refrigerants['refReturnedProducers'],
      //     refSentRecycling: this.value.refrigerants['refSentRecycling'],
      //     refSentDestruction: this.value.refrigerants['refSentDestruction'],
      //     nameplateCap: this.value.refrigerants['nameplateCap'],
      //     particalCharge: this.value.refrigerants['particalCharge'],
      //     fullCharge: this.value.refrigerants['fullCharge']
      //   },
      //   purchasedElectricity: {
      //     amtElecConsumption: this.value.purchasedElectricity['amtElecConsumption'],
      //     units: this.value.purchasedElectricity['units'],
      //     calcAppr: this.value.purchasedElectricity['calcAppr'],
      //     typeEF: this.value.purchasedElectricity['typeEF'],
      //     customEF: this.value.purchasedElectricity['customEF']
      //   },
      // })
      this.ScopeForm.patchValue({
        year: this.value['year'],
        dataset: this.value['dataset'],
        facilityName: this.value['facilityName']
      })
      this.addItemsFromEdit(this.value.stationaryCombustion, "stationary")
      this.addItemsFromEdit(this.value.mobileCombustion, "mobile")
      this.addItemsFromEdit(this.value.refrigerants, "refrigerants")
      this.addItemsFromEdit(this.value.purchasedElectricity, "purchasedElectricity")
      this.addItemsFromEdit(this.value.transportation, "transportation");
      this.stationaryItems.removeAt(this.stationaryItems.length - 1);
      this.mobileItems.removeAt(this.mobileItems.length - 1);
      this.refrigerantItems.removeAt(this.refrigerantItems.length - 1);
      this.purchasedElectricityItems.removeAt(this.purchasedElectricityItems.length - 1);
      this.transportItems.removeAt(this.transportItems.length - 1);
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

  ScGrp() {
    return new FormGroup({
      customEF: new FormControl(false),
      fuel: new FormControl(),
      amtFuel: new FormControl(),
      units: new FormControl(),
    })
  }

  MobGrp() {
    return new FormGroup({
      description: new FormControl(),
      actType: new FormControl(),
      fuelSource: new FormControl(),
      vehicleType: new FormControl(),
      actAmt: new FormControl(),
      unit: new FormControl(),
    })
  }

  RefGrp() {
    return new FormGroup({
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
    })
  }
  PurGrp() {
    return new FormGroup({
      amtElecConsumption: new FormControl(),
      units: new FormControl(),
      calcAppr: new FormControl(),
      typeEF: new FormControl(),
      customEF: new FormControl()
    })
  }
  TransGrp() {
    return new FormGroup({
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
      options1: new FormControl(null),
      options2: new FormControl(null),
      options3: new FormControl(null),
      options1F: new FormControl(null),
      options2F: new FormControl(null),
      leasedSpace: new FormControl(),
      leasedSpaceCo2: new FormControl(),
      leasedSpaceNh4: new FormControl(),
      leasedSpaceN2o: new FormControl(),
      franchisorSpace: new FormControl(),
      franchiseeSpace: new FormControl(),
      franchiseeCo2: new FormControl(),
      franchiseeNh4: new FormControl(),
      franchiseeN2o: new FormControl(),
      lessorS1Co2: new FormControl(),
      lessorS2Co2: new FormControl(),
      franchiseeS1Co2: new FormControl(),
      franchiseeS1Co2Percentage: new FormControl(),
      franchiseeS2Co2: new FormControl(),
      franchiseeS2Co2Percentage: new FormControl(),
      franchiseeS3Co2: new FormControl(),
      franchiseeS3Co2Percentage: new FormControl(),
      unit: new FormControl(),
      customEFSc: new FormControl(false),
      fuelSc: new FormControl(),
      amtFuelSc: new FormControl(),
      unitsSc: new FormControl(),
      calcApprSc: new FormControl(),
      actTypeMc: new FormControl(),
      fuelSourceMc: new FormControl(),
      vehicleTypeMc: new FormControl(),
      actAmtMc: new FormControl(),
      unitMc: new FormControl(),
      refUsedR: new FormControl(),
      typeACandRefEquipR: new FormControl(),
      refInvtryBgnYearR: new FormControl(),
      refInvtryEndYearR: new FormControl(),
      refPurchasedR: new FormControl(),
      refReturnedByUsersR: new FormControl(),
      refReturnedRecyclingR: new FormControl(),
      refChargedEquipmentR: new FormControl(),
      refDeliveredR: new FormControl(),
      refReturnedProducersR: new FormControl(),
      refSentRecyclingR: new FormControl(),
      refSentDestructionR: new FormControl(),
      nameplateCapR: new FormControl(),
      particalChargeR: new FormControl(),
      fullChargeR: new FormControl(),
      calcApprPe: new FormControl(),
      typeEFPe: new FormControl(),
      customEFPe: new FormControl(),
      amtElecConsumptionPe: new FormControl(),
      unitsPe: new FormControl(),
    })
  }

  ScopeForm = new FormGroup({
    year: new FormControl(""),
    dataset: new FormControl(""),
    facilityName: new FormControl(),
    stationaryCombustion: new FormArray([
      this.ScGrp()
    ]),
    mobileCombustion: new FormArray([
      this.MobGrp()
    ]),
    refrigerants: new FormArray([
      this.RefGrp()
    ]),
    purchasedElectricity: new FormArray([
      this.PurGrp()
    ]),
    transportation: new FormArray([
      this.TransGrp()
    ])
  })

  get stationaryItems(): FormArray {
    return this.ScopeForm.get('stationaryCombustion') as FormArray;
  }

  addStationaryItems() {
    this.stationaryItems.push(this.ScGrp());
  }

  deleteStationaryItems(index: number) {
    if (this.stationaryItems.length !== 1) {
      this.stationaryItems.removeAt(index);
    }
  }

  get mobileItems(): FormArray {
    return this.ScopeForm.get('mobileCombustion') as FormArray;
  }

  addMobileItems() {
    this.mobileItems.push(this.MobGrp())
  }

  deleteMobileItems(index: number) {
    if (this.mobileItems.length !== 1) {
      this.mobileItems.removeAt(index);
    }
  }

  get refrigerantItems(): FormArray {
    return this.ScopeForm.get('refrigerants') as FormArray;
  }

  addRefrigerantItems() {
    this.refrigerantItems.push(this.RefGrp())
  }

  deleteRefrigerantItems(index: number) {
    if (this.refrigerantItems.length !== 1) {
      this.refrigerantItems.removeAt(index);
    }
  }

  get purchasedElectricityItems(): FormArray {
    return this.ScopeForm.get('purchasedElectricity') as FormArray;
  }

  addPurchasedElectricityItems() {
    this.purchasedElectricityItems.push(this.PurGrp())
  }

  deletePurchasedElectricityItems(index: number) {
    if (this.purchasedElectricityItems.length !== 1) {
      this.purchasedElectricityItems.removeAt(index);
    }
  }


  get transportItems(): FormArray {
    return this.ScopeForm.get('transportation') as FormArray;
  }
  addTransportItems() {
    this.transportItems.push(this.TransGrp());
  }

  deleteTransportItems(index: number) {
    if (this.transportItems.length !== 1) {
      this.transportItems.removeAt(index);
    }
  }

  addItemsFromEdit(data: any, type: string) {
    data.forEach((element: { [key: string]: any; }) => {
      if (type === "stationary") {

        this.stationaryItems.at(this.stationaryItems.length - 1).patchValue(element);
        this.addStationaryItems();

      }
      if (type === "mobile") {
        this.mobileItems.at(this.mobileItems.length - 1).patchValue(element);
        this.addMobileItems();
      }
      if (type === "refrigerants") {
        this.refrigerantItems.at(this.refrigerantItems.length - 1).patchValue(element);
        this.addRefrigerantItems();
      }
      if (type === "purchasedElectricity") {
        this.purchasedElectricityItems.at(this.purchasedElectricityItems.length - 1).patchValue(element);
        this.addPurchasedElectricityItems();
      }
      if (type === "transportation") {
        this.transportItems.at(this.transportItems.length - 1).patchValue(element);
        this.addTransportItems();
      }
      // this.TransGrp.patchValue(element);
      // this.transportItems.push(this.TransGrp);
    });
  }

  resetOptions(index: number, name: string) {
    if (name === "options1") {
      const cat = this.transportItems.at(index)?.get('category')?.value;
      const opt1 = this.transportItems.at(index)?.get('options1')?.value;
      
      this.transportItems.at(index)?.reset();
      this.transportItems.at(index)?.get('category')?.setValue(cat);
      this.transportItems.at(index)?.get('options1')?.setValue(opt1);
      this.transportItems.at(index)?.get('customEFSc')?.setValue(false);
      // this.transportItems.at(index)?.get(name)?.valueChanges.subscribe(selectedValue => {
      //   this.transportItems.at(index)?.get('options2')?.reset();
      //   this.transportItems.at(index)?.get('options3')?.reset();
      // })
    }
    else if (name === "options2") {
      const cat = this.transportItems.at(index)?.get('category')?.value;
      const opt1 = this.transportItems.at(index)?.get('options1')?.value;
      const opt2 = this.transportItems.at(index)?.get('options2')?.value;
      this.transportItems.at(index)?.reset();
      this.transportItems.at(index)?.get('category')?.setValue(cat);
      this.transportItems.at(index)?.get('options1')?.setValue(opt1);
      this.transportItems.at(index)?.get('options2')?.setValue(opt2);
      this.transportItems.at(index)?.get('customEFSc')?.setValue(false);
      // this.transportItems.at(index)?.get(name)?.valueChanges.subscribe(selectedValue => {
      //   this.transportItems.at(index)?.get('options3')?.reset();
      // })
    }
    else if (name === "options3") {
      const cat = this.transportItems.at(index)?.get('category')?.value;
      const opt1 = this.transportItems.at(index)?.get('options1')?.value;
      const opt2 = this.transportItems.at(index)?.get('options2')?.value;
      const opt3 = this.transportItems.at(index)?.get('options3')?.value;
      this.transportItems.at(index)?.reset();
      this.transportItems.at(index)?.get('category')?.setValue(cat);
      this.transportItems.at(index)?.get('options1')?.setValue(opt1);
      this.transportItems.at(index)?.get('options2')?.setValue(opt2);
      this.transportItems.at(index)?.get('options3')?.setValue(opt3);
      this.transportItems.at(index)?.get('customEFSc')?.setValue(false);
    }
  }

  clearForm(index: number) {    
    const temp = this.transportItems.at(index)?.get('category')?.value;
    this.transportItems.at(index)?.reset();
    this.transportItems.at(index)?.get('category')?.setValue(temp);
    this.transportItems.at(index)?.get('customEFSc')?.setValue(false);
  }

  submit() {
    const body = this.ScopeForm.value;
    const item = this.ScopeForm.value['transportation'];
    delete body['transportation'];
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
