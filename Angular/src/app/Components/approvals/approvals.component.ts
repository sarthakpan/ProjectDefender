import { Component, OnInit } from '@angular/core';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import { ScopeUserData } from 'src/app/Services/interface';

@Component({
  selector: 'app-approvals',
  templateUrl: './approvals.component.html',
  styleUrls: ['./approvals.component.css']
})

export class ApprovalsComponent implements OnInit {
  scopeData!: Array<ScopeUserData>;
  constructor(private api: APIService, private gs: GlobalsService) { }

  ngOnInit(): void {
    if (this.gs.user.role === 'Approver')
      this.api.getScopeUserData(this.gs.user.companyId).subscribe(res => {
        this.scopeData = res;
      })
    else
      this.api.getScopeUserData(this.gs.user.companyId, this.gs.user.id).subscribe(res => {
        this.scopeData = res;
      })
  }
  searchText: string | undefined;

  unsorted(a: any, b: any): number { return 0; }


}
