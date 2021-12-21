import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-approvals',
  templateUrl: './approvals.component.html',
  styleUrls: ['./approvals.component.css']
})

export class ApprovalsComponent implements OnInit {

  constructor() { }

  ngOnInit(): void {
  }
  searchText: string | undefined;
  ScopeData =
    [
      {
        username: "User1",
        year: 2021,
        date: "16/12/2021",
        isApproved: true,
        ef: {
          S1Sc: {
            Fid: 1,
            Year: 2018,
            Cef: "Yes",
            Fuel: "Mobile",
            AoF: 100,
            Unit: "km",
          },
          S1Mc: {
            Year: 2018,
            Desc: "test",
            Fid: 1,
            Atyp: "Distance Activity",
            FS: "test",
            VT: "test",
            ActAmt: 200,
            UoF: "test",
          },
          S1R: {
            Year: 2018,
            Fid: 1,
            Type: "test",
            RefUsed: "test1",
            RIBeginYr: "test2",
            RIEndYr: "test3",
            RPur: "test4",
            RRUsr: "test5",
            RROff: "test6",
            RCE: "test7",
            RDC: "test8",
            RRPro: "test9",
            RSOff: "test10",
            NCpty: "test11",
            DPPartChrg: "test12",
            DPFullChrg: "test13"
          },
          S2Pe: {
            Year: 2019,
            Fid: 4,
            AmtEc: 143,
            Unit: "test",
            CalAppr: "test1",
            Type: "test2",
            Cef: "test3"
          },
          S3T: {
            Year: 2020,
            Desc: "test",
            Cat: "test1",
            Ef: "test2",
            MoT: "test3",
            ActType: "test4",
            VType: "test5",
            AmtAct: 353,
            Unit: "test6",
          },
        }
      },
      {
        username: "User2",
        year: 2020,
        date: "10/10/2021",
        isApproved: false,
        ef: {
          S1Sc: {
            Fid: 1,
            Year: 2019,
            Cef: "Yes",
            Fuel: "Gasoline",
            AoF: 200,
            Unit: "km",
          },
          S1Mc: {
            Year: 2018,
            Desc: "test",
            Fid: 1,
            Atyp: "Fuel Activity",
            FS: "test",
            VT: "test",
            ActAmt: 200,
            UoF: "test",
          },
          S1R: {
            Year: 2018,
            Fid: 1,
            Type: "test",
            RefUsed: "test1",
            RIBeginYr: "test2",
            RIEndYr: "test3",
            RPur: "test4",
            RRUsr: "test5",
            RROff: "test6",
            RCE: "test7",
            RDC: "test8",
            RRPro: "test9",
            RSOff: "test10",
            NCpty: "test11",
            DPPartChrg: "test12",
            DPFullChrg: "test13"
          },
          S2Pe: {
            Year: 2019,
            Fid: 4,
            AmtEc: 143,
            Unit: "test",
            CalAppr: "test1",
            Type: "test2",
            Cef: "test3"
          },
          S3T: {
            Year: 2020,
            Desc: "test",
            Cat: "test1",
            Ef: "test2",
            MoT: "test3",
            ActType: "test4",
            VType: "test5",
            AmtAct: 353,
            Unit: "test6",
          },
        }
      }
    ]
  unsorted(a: any, b: any): number { return 0; }


}
