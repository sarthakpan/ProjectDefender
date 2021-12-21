import { Component, Input, OnInit } from '@angular/core';

@Component({
  selector: 'app-scope-view',
  templateUrl: './scope-view.component.html',
  styleUrls: ['./scope-view.component.css']
})
export class ScopeViewComponent implements OnInit {

  @Input() public ScopeData={};
  @Input() public idx: any;
  @Input() public isApproved: any;
  

  constructor() {
    
  }
  
  ngOnInit(): void {
    console.log(this.ScopeData);
  }
  unsorted(a: any, b: any): number { return 0; }
  updateApprove(status:boolean){
    alert('Status changed to '+status);
  }
}
