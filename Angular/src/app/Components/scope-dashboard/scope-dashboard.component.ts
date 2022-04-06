import { KeyValue } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { APIService } from 'src/app/Services/api.services';
import { GlobalsService } from 'src/app/Services/globals.service';
import { EChartsOption } from 'echarts';

@Component({
  selector: 'app-scope-dashboard',
  templateUrl: './scope-dashboard.component.html',
  styleUrls: ['./scope-dashboard.component.css']
})
export class ScopeDashboardComponent implements OnInit {
  summaryData=new Map<string, any>();
  companyName!: String;
  selectedValue!: String;
  dataValue: string = 'Stationary combustion';
  viewTable=false;
  originalOrder = (a: KeyValue<number, string>, b: KeyValue<number, string>): number => {
    return 0;
  }
  xData:any;
  chardData:any=[];
  chartOption!: EChartsOption;
  parentCompanyName!: string;
  
  constructor(private api: APIService, private gs: GlobalsService) {
    this.api.getSummary(this.gs.user.companyId).subscribe(res => {
      this.summaryData = res;
      this.selectedValue = Object.keys(this.summaryData)[0];
      this.xData = Object.keys(this.summaryData);
      this.setChartData(this.dataValue);
    })
    // console.log(this.summaryData);
    
    this.companyName = this.gs.user.companyName;
    this.parentCompanyName = this.gs.user.parentCompanyName;
  }
  setChartData(name:string){
    this.chardData=[]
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
          lineStyle:{
            color: '#0f0'
          }
        },
      ],
    };    
  }
  ngOnInit(): void {
    
  }
  getValues(key:string){
    const temp: any[]=[]
    Object.values(this.summaryData).filter(val => {
      temp.push(val[key]);
    });
    return temp;
  }
}
