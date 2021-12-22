import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

const API_URL = 'http://127.0.0.1:2700/api/';

@Injectable({
    providedIn: 'root'
})
export class APIService {
    constructor(private http: HttpClient) { }

    getUsers(): Observable<any> {
        console.log("Inside API Service");
        
        return this.http.get(API_URL + 'user');
    }

    getBussiness(companyId:String): Observable<any>{
        return this.http.get(API_URL + 'business?companyId='+companyId);
    }
}