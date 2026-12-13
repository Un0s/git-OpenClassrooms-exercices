import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CoutryCardComponent } from './country-card.component';

describe('CoutryCardComponent', () => {
  let component: CoutryCardComponent;
  let fixture: ComponentFixture<CoutryCardComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [CoutryCardComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CoutryCardComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
