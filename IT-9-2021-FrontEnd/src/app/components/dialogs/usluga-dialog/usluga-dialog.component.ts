import { Component, Inject, OnInit } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Filijala } from 'src/app/models/filijala';
import { KorisnikUsluge } from 'src/app/models/korisnik-usluge';
import { Usluga } from 'src/app/models/usluga';
import { FilijalaService } from 'src/app/service/filijala.service';
import { KorisnikUslugeService } from 'src/app/service/korisnik-usluge.service';
import { UslugaService } from 'src/app/service/usluga.service';

@Component({
  selector: 'app-usluga-dialog',
  templateUrl: './usluga-dialog.component.html',
  styleUrls: ['./usluga-dialog.component.css']
})
export class UslugaDialogComponent implements OnInit{

  flag!:number;
  korisnici!:KorisnikUsluge[];
  constructor(
    public snackBar: MatSnackBar,
    public dialogRef: MatDialogRef<Usluga>,
    @Inject (MAT_DIALOG_DATA) public data: Usluga,
    public service: UslugaService,
    public filijalaService: FilijalaService,
    public korisnikService: KorisnikUslugeService
  ){}

  ngOnInit(): void {
    this.korisnikService.getAllKorisnici().subscribe(
      (data)=>{
        this.korisnici = data;
      }
    )
  }

  public compare(a:Usluga, b:Usluga){
    return a.id==b.id;
  }

  public add(){
    this.service.createUsluga(this.data).subscribe(
      (data)=>{
        this.snackBar.open(`Usluga ${data.naziv} je uspesno dodata`, 'U redu', {duration:2500});
      }
    ),
    (error:Error)=>{
      console.log(error.name + ' ' + error.message);
      this.snackBar.open('Neuspesno dodavanje', 'Zatvori', {duration:1500});
    }
  }

  public update(){
    this.service.updateUsluga(this.data).subscribe(
      (data)=>{
        this.snackBar.open(`Usluga ${data.adresa} je uspesno azurirana`, 'U redu', {duration:2500});
      }
    ),
    (error:Error)=>{
      console.log(error.name + ' ' + error.message);
      this.snackBar.open('Neuspesno azuriranje', 'Zatvori', {duration:1500});
    }
  }

  public delete(){
    this.service.deleteUsluga(this.data.id).subscribe(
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
