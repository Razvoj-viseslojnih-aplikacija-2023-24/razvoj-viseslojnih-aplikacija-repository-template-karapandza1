package rva.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import rva.models.KorisnikUsluge;
import rva.services.KorisnikUslugeService;

@CrossOrigin
@RestController
public class KorisnikUslugeController {
	@Autowired
	private KorisnikUslugeService service;
	
	@GetMapping("/korisnikUsluge") //skracena verzija request mapping anotacije
	//@RequestMaping(method = RequestMethod.GET, path = "/korisnikUsluge")
	public List<KorisnikUsluge> getAllKorisnikUsluge(){
		return service.getAll();
	}
	
	@GetMapping("/korisnikUsluge/id/{id}")
	public ResponseEntity<?> getKorisnikUslugeById(@PathVariable int id){
		Optional<KorisnikUsluge> korisnikUsluge = service.findById(id);
		if(korisnikUsluge.isPresent()) {
			return ResponseEntity.ok(korisnikUsluge.get());
		}
		return ResponseEntity.status(404).body("Resource with requested ID: "+id+" does not exist!");
	}
	
	@GetMapping("/korisnikUsluge/ime/{ime}")
	public ResponseEntity<?> getKorisnikUslugeByIme(@PathVariable String ime){
		List<KorisnikUsluge> korisnici = service.getKorisnikUslugeByIme(ime);
		if(korisnici.isEmpty()) {
			return ResponseEntity.status(404).body("Resources with Ime: "+ime+" do not exist!");
		}
		return ResponseEntity.ok(korisnici);
	}
	
	@PostMapping("/korisnikUsluge")
	public ResponseEntity<?> createKorisnikUsluge(@RequestBody KorisnikUsluge korisnik){
		if(service.existsById(korisnik.getId())) {
			return ResponseEntity.status(409).body("Resource already exists!");
		}
		KorisnikUsluge savedKorisnik = service.create(korisnik);
		URI uri = URI.create("/korisnikUsluge/id/"+savedKorisnik.getId());
		return ResponseEntity.created(uri).body(savedKorisnik);	
	}
	
	@PutMapping("/korisnikUsluge/id/{id}")
	public ResponseEntity<?> updateKorisnikUsluge(@RequestBody KorisnikUsluge korisnik, @PathVariable int id){
		Optional<KorisnikUsluge> updatedKorisnik = service.update(korisnik, id);
		if(updatedKorisnik.isPresent()) {
			return ResponseEntity.ok(updatedKorisnik.get());		
			}
		return ResponseEntity.status(404).body("Resource with requesed ID: "+id+" could not be updated because it does not exist!");
	}
	
	@DeleteMapping("/korisnikUsluge/id/{id}")
	public ResponseEntity<?> deleteKorisnikUsluge(@PathVariable int id){
		if(service.existsById(id)) {
			service.delete(id);
			return ResponseEntity.ok("Resource with ID: "+id+" has been deleted");
		}
		return ResponseEntity.status(404).body("Resource with requested ID: "+id+" could not be deleted because it does not exist");
	}

}