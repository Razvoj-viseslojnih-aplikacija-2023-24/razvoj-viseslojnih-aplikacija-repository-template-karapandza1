import { Component, Input, OnChanges, OnDestroy, OnInit, SimpleChanges, ViewChild } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { MatTableDataSource } from '@angular/material/table';
import { Subscription } from 'rxjs';
import { Usluga } from 'src/app/models/usluga';
import { UslugaService } from 'src/app/service/usluga.service';
import { UslugaDialogComponent } from '../../dialogs/usluga-dialog/usluga-dialog.component';
import { Filijala } from 'src/app/models/filijala';
import { KorisnikUsluge } from 'src/app/models/korisnik-usluge';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';

@Component({
  selector: 'app-usluga',
  templateUrl: './usluga.component.html',
  styleUrls: ['./usluga.component.css']
})
export class UslugaComponent implements OnInit, OnDestroy, OnChanges {

  displayedColumns = ['id','naziv','opisUsluge','datumUgovora','provizija','korisnik','actions'];
  dataSource!:MatTableDataSource<Usluga>;
  subscription!:Subscription;


  @ViewChild(MatSort, {static:false}) sort!:MatSort;
  @ViewChild(MatPaginator, {static:false}) paginator!:MatPaginator;

  @Input()
  childSelectedFilijala!:Filijala;

  constructor(private service:UslugaService, public dialog:MatDialog){}


  ngOnChanges(changes: SimpleChanges): void {
    this.loadData();
  }

  ngOnDestroy(): void {
      this.subscription.unsubscribe();
  }
  ngOnInit(): void {
      this.loadData();
  }

  public loadData(){
    this.subscription = this.service.getUslugeByFilijala(this.childSelectedFilijala.id)
    .subscribe(
      (data)=>{
        this.dataSource = new MatTableDataSource(data);
        this.dataSource.sort = this.sort;
        this.dataSource.paginator = this.paginator;
      }
    ),
    (error:Error)=>{
      console.log(error.name + ' '+ error.message);

    }
  }

  public openDialog(flag:number, id?:number, naziv?:string, opisUsluge?:string, datumUgovora?:Date, provizija?:number,  korisnik?:KorisnikUsluge){
    const dialogRef = this.dialog.open(UslugaDialogComponent, {data:{id,naziv, opisUsluge,datumUgovora,provizija,korisnik}});
    dialogRef.componentInstance.flag = flag;
    dialogRef.componentInstance.data.filijala=this.childSelectedFilijala;
    dialogRef.afterClosed().subscribe(
      (result)=>{
        if(result==1){
          this.loadData();
        }
      }
    );
  }
  public applyFilter(filter:any){
    filter=filter.target.value;
    filter=filter.trim();
    filter = filter.toLocaleLowerCase();
    this.dataSource.filter = filter;
  }

}

