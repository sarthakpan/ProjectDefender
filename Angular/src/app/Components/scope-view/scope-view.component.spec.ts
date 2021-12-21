import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ScopeViewComponent } from './scope-view.component';

describe('ScopeViewComponent', () => {
  let component: ScopeViewComponent;
  let fixture: ComponentFixture<ScopeViewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ScopeViewComponent ]
    })
    .compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(ScopeViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
