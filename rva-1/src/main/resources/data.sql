insert into banka(id, naziv, kontakt, pib)
values (nextval('banka_seq'), 'Banka Intesa', '0601234567', 112233);

insert into banka(id, naziv, kontakt, pib)
values (nextval('banka_seq'), 'UniCredit', '0613004455', 123456);

insert into banka(id, naziv, kontakt, pib)
values (nextval('banka_seq'), 'Banka postanska stedionica', '0642295835', 656565);

insert into banka(id, naziv, kontakt, pib)
values (nextval('banka_seq'), 'Adiko Banka', '0606131494', 381381);





insert into korisnik_usluge(id, ime, prezime, maticni_broj)
values (nextval('korisnik_usluge_seq'), 'Marko', 'Karapandzic','3008002773610');

insert into korisnik_usluge(id, ime, prezime, maticni_broj)
values (nextval('korisnik_usluge_seq'), 'Stefan', 'Cvetkovic','2005001773225');

insert into korisnik_usluge(id, ime, prezime, maticni_broj)
values (nextval('korisnik_usluge_seq'), 'Ognjen', 'Jovanovic','2507000773611');

insert into korisnik_usluge(id, ime, prezime, maticni_broj)
values (nextval('korisnik_usluge_seq'), 'Marko', 'Komluski','0205973773618');





insert into filijala(id, adresa, broj_pultova, poseduje_sef, banka)
values(nextval('filijala_seq'), 'Bulevar Oslobodjenja 147', 5, true, 2);

insert into filijala(id, adresa, broj_pultova, poseduje_sef, banka)
values(nextval('filijala_seq'), 'Pavla Papa 10', 4, true, 1);

insert into filijala(id, adresa, broj_pultova, poseduje_sef, banka)
values(nextval('filijala_seq'), 'Janka Cmelika 44', 6, false, 3);

insert into filijala(id, adresa, broj_pultova, poseduje_sef, banka)
values(nextval('filijala_seq'), 'Zeleznicka 21', 4, false, 4);



insert into usluga(id, naziv, opis_usluge, datum_ugovora, provizija, filijala, korisnik)
values(nextval('usluga_seq'), 'Kredit', 'Zahtev za podizanje kredita', to_date('04.03.2021.','dd.mm.yyyy.'), 1.5, 1,2);

insert into usluga(id, naziv, opis_usluge, datum_ugovora, provizija, filijala, korisnik)
values(nextval('usluga_seq'), 'Isplata gotovine', 'Licno podizanje novca', to_date('29.02.2024.','dd.mm.yyyy.'), 2, 3,4);

insert into usluga(id, naziv, opis_usluge, datum_ugovora, provizija, filijala, korisnik)
values(nextval('usluga_seq'), 'Uvid u stanje', 'Provera stanja sredstava na racunu', to_date('30.8.2022.','dd.mm.yyyy.'), 1.2, 4,1);

insert into usluga(id, naziv, opis_usluge, datum_ugovora, provizija, filijala, korisnik)
values(nextval('usluga_seq'), 'Isplata gotovine', 'Podizanje gotovine na bankomatu', to_date('4.1.2024.','dd.mm.yyyy.'), 2.2, 2,3);