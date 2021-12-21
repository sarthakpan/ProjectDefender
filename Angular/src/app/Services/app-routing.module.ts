import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AboutComponent } from '../Components/about/about.component';
import { ApprovalsComponent } from '../Components/approvals/approvals.component';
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



const routes: Routes = [
  { path: 'home', component: HomeComponent },
  { path: 'addData', component: ScopeInputsComponent },
  { path: 'about', component: AboutComponent },
  { path: 'approvals', component: ApprovalsComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'login', component: LoginComponent },
  { path: 'scopeView', component: ScopeViewComponent },
  { path: 'changepassword', component: ChangePasswordComponent },
  { path: 'customeemission', component: CustomEmissionComponent },
  { path: 'facilityinfo', component: FacilityInfoComponent },
  { path: 'forgetpassword', component: ForgetPasswordComponent },
  { path: 'forgetuser', component: ForgetUserComponent },
  { path: 'inventorydata', component: InventorDataComponent },
  { path: 'profile', component: ProfileComponent },
  { path: 'resetpassword', component: ResetPasswordComponent },
  { path: 'resetusername', component: ResetUsernameComponent },
  { path: 'scopeDashboard', component: ScopeDashboardComponent },
  { path: '', redirectTo: 'home', pathMatch: 'full'},
  { path: '**', component: PageNotFoundComponent },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
