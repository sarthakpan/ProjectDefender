import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';
import { ScopeUserData, Users } from './interface';

@Injectable({
  providedIn: 'root',
})
export class GlobalsService {
  public user!: Users;

  constructor() {
    this.user = JSON.parse(localStorage.getItem('myData')!);
  }

  setUserData(data: Users) {
    const jsonData = JSON.stringify(data);
    localStorage.setItem('myData', jsonData);
    this.user = data;
  }

  getUserData() {
    const data = JSON.parse(localStorage.getItem('myData')!);
    return data;
  }

  clearUserData() {
    localStorage.removeItem('myData');
    this.user = {} as Users;
  }
}
