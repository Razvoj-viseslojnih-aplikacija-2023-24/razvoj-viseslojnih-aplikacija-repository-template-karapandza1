import { ComponentFixture, TestBed } from '@angular/core/testing';

import { KorisnikUslugeDialogComponent } from './korisnik-usluge-dialog.component';

describe('KorisnikUslugeDialogComponent', () => {
  let component: KorisnikUslugeDialogComponent;
  let fixture: ComponentFixture<KorisnikUslugeDialogComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [KorisnikUslugeDialogComponent]
    });
    fixture = TestBed.createComponent(KorisnikUslugeDialogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
