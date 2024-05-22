import { ComponentFixture, TestBed } from '@angular/core/testing';

import { FilijalaDialogComponent } from './filijala-dialog.component';

describe('FilijalaDialogComponent', () => {
  let component: FilijalaDialogComponent;
  let fixture: ComponentFixture<FilijalaDialogComponent>;

  beforeEach(() => {
    TestBed.configureTestingModule({
      declarations: [FilijalaDialogComponent]
    });
    fixture = TestBed.createComponent(FilijalaDialogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
