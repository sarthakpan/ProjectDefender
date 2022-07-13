import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Users } from './interface';

const API_URL = 'http://192.168.0.104:2700/api/';

@Injectable({
    providedIn: 'root'
})
export class APIService {
    constructor(private http: HttpClient) { }


    getUsers(): Observable<any> {
        return this.http.get(API_URL + 'user');
    }

    postUser(body: any): Observable<any> {
        const headers = new HttpHeaders().set("Content-Type", "application/json");
        return this.http.post(API_URL + 'user', JSON.stringify(body), { headers })
    }

    putUpdateUser(body: any): Observable<any> {
        const headers = new HttpHeaders().set("Content-Type", "application/json");
        return this.http.put(API_URL + 'userupdate', JSON.stringify(body), { headers })
    }

    getLogin(emailId: String, password: String): Observable<any> {
        return this.http.get(API_URL + 'login?emailId=' + emailId + '&password=' + password);
    }

    putChangePassword(emailId: String, body: any): Observable<any> {
        const headers = new HttpHeaders().set("Content-Type", "application/json");
        return this.http.put(API_URL + 'changepassword?emailId=' + emailId, JSON.stringify(body), { headers })
    }

    getValidateEmail(emailId: String): Observable<any> {
        return this.http.get(API_URL + 'validateemail?emailId=' + emailId)
    }

    putPasswordUpdate(emailId: String, password: String): Observable<any> {
        return this.http.put(API_URL + 'resetpassword?emailId=' + emailId + '&password=' + password, {})
    }

    getBusiness(companyId: String): Observable<any> {
        console.log(API_URL + 'business?companyId=' + companyId);
        
        return this.http.get(API_URL + 'business?companyId=' + companyId);
    }

    putBusinessFacilityData(companyId: String, body: any): Observable<any> {
        const headers = new HttpHeaders().set("Content-Type", "application/json");
        return this.http.put(API_URL + 'business/facilityinfo/' + companyId, JSON.stringify(body), { headers })
    }

    putBusinessInventoryData(companyId: String, body: any): Observable<any> {
        const headers = new HttpHeaders().set("Content-Type", "application/json");
        return this.http.put(API_URL + 'business/inventorydata/' + companyId, JSON.stringify(body), { headers })
    }

    putBusinessCustomEfData(companyId: String, body: any): Observable<any> {
        const headers = new HttpHeaders().set("Content-Type", "application/json");
        return this.http.put(API_URL + 'business/customef/' + companyId, JSON.stringify(body), { headers })
    }

    deleteBusiness(urlpath: String, companyId: String, id: String): Observable<any> {
        return this.http.delete(API_URL + 'business/' + urlpath + '?companyId=' + companyId + '&id=' + id);
    }

    getScopeUserData(companyId: String, userId?: String): Observable<any> {
        if (!userId)
            return this.http.get(API_URL + 'scopeuserdata?CompanyId=' + companyId);
        else
            return this.http.get(API_URL + 'scopeuserdata?CompanyId=' + companyId + '&userId=' + userId);
    }

    putScopeUserData(Id: String, status: String, message?: String): Observable<any> {
        const headers = new HttpHeaders().set("Content-Type", "application/json");
        const body = { "status": status, "message": message }
        return this.http.put(API_URL + 'scopeuserdata?Id=' + Id, JSON.stringify(body), { headers })
    }

    putScopeUserDataUpdate(Id: String, body: any): Observable<any> {
        const headers = new HttpHeaders().set("Content-Type", "application/json");
        return this.http.put(API_URL + 'scopeuserdataupdate?Id=' + Id, JSON.stringify(body), { headers })
    }

    postScopeUserData(body: any): Observable<any> {
        const headers = new HttpHeaders().set("Content-Type", "application/json");
        return this.http.post(API_URL + 'scopeuserdata', JSON.stringify(body), { headers })
    }

    getDropdowns(): Observable<any> {
        return this.http.get(API_URL + "dropdown")
    }

    getCompany(): Observable<any> {
        return this.http.get(API_URL + 'company')
    }

    postCompany(body: any): Observable<any> {
        const headers = new HttpHeaders().set("Content-Type", "application/json");
        return this.http.post(API_URL + 'company', JSON.stringify(body), { headers })
    }

    getSummary(companyId: String): Observable<any> {
        return this.http.get(API_URL + 'summary?companyId=' + companyId)
    }

    getSuperSummary(companyName: String): Observable<any> {
        return this.http.get(API_URL + 'supersummary?parentCompanyName=' + companyName)
    }

    postFileUpload(body: any, file: File): Observable<any> {
        // const headers = new HttpHeaders().set("Content-Type", "multipart/form-data");
        const formdata: FormData = new FormData();

        formdata.append('file', file);
        formdata.append('body', JSON.stringify(body))

        return this.http.post(API_URL + 'upload', formdata)
    }
}