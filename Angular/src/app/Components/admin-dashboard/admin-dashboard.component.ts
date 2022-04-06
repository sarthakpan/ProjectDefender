import { KeyValue } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import { EChartsOption } from 'echarts';

@Component({
  selector: 'app-admin-dashboard',
  templateUrl: './admin-dashboard.component.html',
  styleUrls: ['./admin-dashboard.component.css']
})
export class AdminDashboardComponent implements OnInit {
  summaryData = new Map<string, any>();
  dataFor = 'All';
  responseData: any;
  companyName!: String;
  selectedValue!: String;
  dataValue: string = 'Stationary combustion';
  viewTable = false;
  originalOrder = (a: KeyValue<number, string>, b: KeyValue<number, string>): number => {
    return 0;
  }
  xData: any;
  chardData: any = [];
  chartOption!: EChartsOption;
  parentCompanyName!: string;
  company: any;
  facility: any;
  facilityData: any;
  facilityYear: any;
  facilitySelected!: string;
  constructor(private api: APIService, private gs: GlobalsService) {
    this.api.getSuperSummary(gs.user.companyName).subscribe(res => {
      this.summaryData = res['company'][this.dataFor];
      this.facilityData = res['facility'][this.dataFor]
      this.responseData = res;
      this.facilityYear = []
      for (let key in this.facilityData) {
        this.facilityYear = this.facilityYear.concat(Object.keys(this.facilityData[key]));
      }
      this.facilityYear.sort();
      this.company = res['company'];
      this.facility = res['facility'];
      this.selectedValue = Object.keys(this.summaryData)[0];
      this.xData = Object.keys(this.summaryData);
      this.setChartData(this.dataValue);
    })
    this.companyName = this.gs.user.companyName;
    this.parentCompanyName = this.gs.user.parentCompanyName;
  }
  setChartData(name: string) {
    this.chardData = []
    Object.values(this.summaryData).filter(val => {
      this.chardData.push(val[name]);
    });
    this.chartOption = {
      tooltip: {
        trigger: 'axis'
      },
      xAxis: {
        type: 'category',
        data: this.xData,
      },
      yAxis: {
        type: 'value',
      },
      series: [
        {
          data: this.chardData,
          type: 'line',
          symbolSize: 20,
          lineStyle: {
            color: '#0f0'
          }
        },
      ],
    };
  }
  ngOnInit(): void {
  }
  getValues(key: string) {
    const temp: any[] = []
    Object.values(this.summaryData).filter(val => {
      temp.push(val[key]);
    });
    return temp;
  }

  getValues2(key: string) {
    const temp: any[] = []
    for (let year of this.facilityYear) {
      try {
        temp.push(this.facilityData[this.facilitySelected][year][key]);
      }
      catch {
        temp.push("0.0")
      }
      // console.log(this.facilityData[fac][year][key]);
    }
    return temp;
  }

  changeData(value: any) {
    this.dataFor = value
    this.summaryData = this.company[this.dataFor]
    this.facilityData = this.facility[this.dataFor]
    this.facilityYear = []
    for (let key in this.facilityData) {
      this.facilityYear = this.facilityYear.concat(Object.keys(this.facilityData[key]));
    }
    this.facilityYear.sort();
    this.selectedValue = Object.keys(this.summaryData)[0];
    this.xData = Object.keys(this.summaryData);
    this.setChartData(this.dataValue);
    this.facilitySelected = Object.keys(this.facilityData)[0]
    // console.log(this.summaryData,this.xData);


  }
}
