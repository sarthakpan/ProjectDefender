import { Component, Input, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-scope-view',
  templateUrl: './scope-view.component.html',
  styleUrls: ['./scope-view.component.css']
})
export class ScopeViewComponent implements OnInit {

  @Input() public ScopeData: any;
  @Input() public idx: any;
  @Input() public isApproved: any;

  S1Sc: any;
  S1Mc: any;
  S2Pe: any;
  S1R: any;
  S3T: any;
  general: any;
  constructor(private api: APIService, private gs: GlobalsService, private router: Router) {
  }
  userRole = this.gs.user.role
  userId = this.gs.user.id
  msg!: string;
  ngOnInit(): void {
    this.general =  this.ScopeData
    this.S1Mc = this.ScopeData.mobileCombustion
    this.S2Pe = this.ScopeData.purchasedElectricity
    this.S1R = this.ScopeData.refrigerants
    this.S1Sc = this.ScopeData.stationaryCombustion
    this.S3T = this.ScopeData.transportation
    // console.log(this.S3T)
  }
  unsorted(a: any, b: any): number { return 0; }

  updateApprove(status: string) {
    if (status === 'Pending') {
      Swal.fire({
        input: 'textarea',
        inputLabel: 'Message',
        inputPlaceholder: 'Type your message here...',
        inputAttributes: {
          'aria-label': 'Type your message here'
        },
        showCancelButton: true
      }).then(res => {
        if (res.isConfirmed) {
          this.msg = res.value
          // console.log(this.msg);
          this.api.putScopeUserData(this.ScopeData.id, status, this.msg).subscribe();
          window.location.reload();
        }
      })

    }
    else {
      this.api.putScopeUserData(this.ScopeData.id, status).subscribe();
      window.location.reload();
    }
  }
  editData(){
    this.router.navigateByUrl('/addData', { state: { "scopeData": this.ScopeData } })
  }
}
