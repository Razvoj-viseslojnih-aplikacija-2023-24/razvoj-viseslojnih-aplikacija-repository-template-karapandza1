package rva.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import rva.models.Filijala;
import rva.models.KorisnikUsluge;
import rva.models.Usluga;
import rva.services.FilijalaService;
import rva.services.KorisnikUslugeService;
import rva.services.UslugaService;


@RestController
public class UslugaController {

	@Autowired
	private UslugaService service;
	
	@Autowired
	private KorisnikUslugeService korisnikService;
	
	@Autowired 
	private FilijalaService filijalaService;
	
	@GetMapping("/usluga/korisnikUsluge/{foreignKey}")
	public ResponseEntity<?> getUslugeByKorisnici(@PathVariable int foreignKey){
		Optional<KorisnikUsluge> korisnik = korisnikService.findById(foreignKey);
		if(korisnik.isPresent()) {
			List<Usluga> usluge = service.getByForeignKey(korisnik.get());
			if(usluge.isEmpty()) {
				return ResponseEntity.status(404).body("Resource with foreign key: "+foreignKey+" do not exist!");
			}else {
				return ResponseEntity.ok(usluge);
			}	
		}
		return ResponseEntity.status(400).body("Invalid foreign key!");
	}
	
	@GetMapping("/usluga/filijala/{foreignKey}")
	public ResponseEntity<?> getUslugeByFilijale (@PathVariable int foreignKey){
		Optional<Filijala> filijala = filijalaService.findById(foreignKey);
		if(filijala.isPresent()) {
			List<Usluga> usluge = service.getByForeignKey(filijala.get());
			if(usluge.isEmpty()) {
				return ResponseEntity.status(404).body("Resource with foreign key: "+foreignKey+" do not exist!");
			}else {
				return ResponseEntity.ok(usluge);
			}
		}
		return ResponseEntity.status(400).body("Invalid foreign key!");
	}
	
}