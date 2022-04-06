import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AboutComponent } from '../Components/about/about.component';
import { AdminDashboardComponent } from '../Components/admin-dashboard/admin-dashboard.component';
import { AdminLoginComponent } from '../Components/admin-login/admin-login.component';
import { ApprovalsComponent } from '../Components/approvals/approvals.component';
import { BusinessViewComponent } from '../Components/business-view/business-view.component';
import { ChangePasswordComponent } from '../Components/change-password/change-password.component';
import { CustomEmissionComponent } from '../Components/custom-emission/custom-emission.component';
import { FacilityInfoComponent } from '../Components/facility-info/facility-info.component';
import { ForgetPasswordComponent } from '../Components/forget-password/forget-password.component';
import { ForgetUserComponent } from '../Components/forget-user/forget-user.component';
import { HomeComponent } from '../Components/home/home.component';
import { InventorDataComponent } from '../Components/inventor-data/inventor-data.component';
import { LoginComponent } from '../Components/login/login.component';
import { PageNotFoundComponent } from '../Components/page-not-found/page-not-found.component';
import { ProfileComponent } from '../Components/profile/profile.component';
import { RegisterComponent } from '../Components/register/register.component';
import { ResetPasswordComponent } from '../Components/reset-password/reset-password.component';
import { ResetUsernameComponent } from '../Components/reset-username/reset-username.component';
import { ScopeDashboardComponent } from '../Components/scope-dashboard/scope-dashboard.component';
import { ScopeInputsComponent } from '../Components/scope-inputs/scope-inputs.component';
import { ScopeViewComponent } from '../Components/scope-view/scope-view.component';
import { AuthGuardService, LoggedInAuthGuard } from './auth-guard.service';



const routes: Routes = [
  { path: 'home', component: HomeComponent },
  { path: 'addData', component: ScopeInputsComponent, canActivate: [AuthGuardService] },
  { path: 'about', component: AboutComponent },
  { path: 'approvals', component: ApprovalsComponent, canActivate: [AuthGuardService] },
  { path: 'register', component: RegisterComponent, canActivate: [LoggedInAuthGuard] },
  { path: 'login', component: LoginComponent, canActivate: [LoggedInAuthGuard] },
  { path: 'scopeView', component: ScopeViewComponent, canActivate: [AuthGuardService] },
  { path: 'changepassword', component: ChangePasswordComponent, canActivate: [AuthGuardService] },
  { path: 'customeemission', component: CustomEmissionComponent, canActivate: [AuthGuardService] },
  { path: 'facilityinfo', component: FacilityInfoComponent, canActivate: [AuthGuardService] },
  { path: 'forgetpassword', component: ForgetPasswordComponent },
  { path: 'inventorydata', component: InventorDataComponent, canActivate: [AuthGuardService] },
  { path: 'profile', component: ProfileComponent, canActivate: [AuthGuardService] },
  { path: 'resetpassword', component: ResetPasswordComponent },
  { path: 'scopeDashboard', component: ScopeDashboardComponent, canActivate: [AuthGuardService] },
  { path: 'businessview', component: BusinessViewComponent, canActivate: [AuthGuardService] },
  { path: 'admin', component: AdminLoginComponent },
  { path: 'admindashboard', component: AdminDashboardComponent },
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: '**', component: PageNotFoundComponent },
];

@NgModule({
  imports: [RouterModule.forRoot(routes, { onSameUrlNavigation: 'reload' })],
  exports: [RouterModule]
})
export class AppRoutingModule { }
