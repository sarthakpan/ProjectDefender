import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { HttpClientModule } from '@angular/common/http';
import { AppRoutingModule } from './Services/app-routing.module';
import { AppComponent } from './app.component';
import { ScopeInputsComponent } from './Components/scope-inputs/scope-inputs.component';
import { PageNotFoundComponent } from './Components/page-not-found/page-not-found.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HeaderComponent } from './Components/header/header.component';
import { HomeComponent } from './Components/home/home.component';
import { FooterComponent } from './Components/footer/footer.component';
import { AboutComponent } from './Components/about/about.component';
import { ApprovalsComponent } from './Components/approvals/approvals.component';
import { RegisterComponent } from './Components/register/register.component';
import { LoginComponent } from './Components/login/login.component';
import { ScopeViewComponent } from './Components/scope-view/scope-view.component';
import { ScopeDashboardComponent } from './Components/scope-dashboard/scope-dashboard.component';
import { SearchFilterPipe } from './Services/search-filter.pipe';
import { ChangePasswordComponent } from './Components/change-password/change-password.component';
import { CustomEmissionComponent } from './Components/custom-emission/custom-emission.component';
import { FacilityInfoComponent } from './Components/facility-info/facility-info.component';
import { ForgetPasswordComponent } from './Components/forget-password/forget-password.component';
import { ForgetUserComponent } from './Components/forget-user/forget-user.component';
import { InventorDataComponent } from './Components/inventor-data/inventor-data.component';
import { ProfileComponent } from './Components/profile/profile.component';
import { ResetPasswordComponent } from './Components/reset-password/reset-password.component';
import { ResetUsernameComponent } from './Components/reset-username/reset-username.component';

@NgModule({
  declarations: [
    AppComponent,
    ScopeInputsComponent,
    PageNotFoundComponent,
    HeaderComponent,
    HomeComponent,
    FooterComponent,
    AboutComponent,
    ApprovalsComponent,
    RegisterComponent,
    LoginComponent,
    ScopeViewComponent,
    ScopeDashboardComponent,
    ChangePasswordComponent,
    CustomEmissionComponent,
    FacilityInfoComponent,
    ForgetPasswordComponent,
    ForgetUserComponent,
    InventorDataComponent,
    ProfileComponent,
    ResetPasswordComponent,
    ResetUsernameComponent,
    SearchFilterPipe
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule,
    ReactiveFormsModule,
    HttpClientModule 
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
