import { Component, Inject } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { MatSnackBar } from '@angular/material/snack-bar';
import { KorisnikUsluge } from 'src/app/models/korisnik-usluge';
import { KorisnikUslugeService } from 'src/app/service/korisnik-usluge.service';

@Component({
  selector: 'app-korisnik-usluge-dialog',
  templateUrl: './korisnik-usluge-dialog.component.html',
  styleUrls: ['./korisnik-usluge-dialog.component.css']
})
export class KorisnikUslugeDialogComponent {

  flag!:number;
  constructor(
    public snackBar: MatSnackBar,
    public dialogRef: MatDialogRef<KorisnikUsluge>,
    @Inject (MAT_DIALOG_DATA) public data: KorisnikUsluge,
    public service: KorisnikUslugeService
  ){}
  
  public add(){
    this.service.createKorisnikUsluge(this.data).subscribe(
      (data)=>{
        this.snackBar.open(`Korisnik sa maticnim brojem ${data.maticniBroj} je uspesno dodat`, 'U redu', {duration:2500});
      }
    ),
    (error:Error)=>{
      console.log(error.name + ' ' + error.message);
      this.snackBar.open('Neuspesno dodavanje', 'Zatvori', {duration:1500});
    }
  }

  public update(){
    this.service.updateKorisnikUsluge(this.data).subscribe(
      (data)=>{
        this.snackBar.open(`Korisnik sa  maticnim brojem ${data.maticniBroj} je uspesno azuriran`, 'U redu', {duration:2500});
      }
    ),
    (error:Error)=>{
      console.log(error.name + ' ' + error.message);
      this.snackBar.open('Neuspesno azuriranje', 'Zatvori', {duration:1500});
    }
  }

  public delete(){
    this.service.deleteKorisnikUsluge(this.data.id).subscribe(
      (data)=>{
        this.snackBar.open(`${data}`,'U redu', {duration:2500});
      }
    ),
    (error:Error)=>{
      console.log(error.name + ' ' + error.message);
      this.snackBar.open('Neuspesno brisanje', 'Zatvori', {duration:1500});
    }
  }

  public cancel(){
    this.dialogRef.close();
    this.snackBar.open('Odustali ste od izmena','Zatvori',{duration:2500});
  }
}
