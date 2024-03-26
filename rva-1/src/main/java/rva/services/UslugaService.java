package rva.services;

import java.util.List;

import org.springframework.stereotype.Service;

import rva.models.Filijala;
import rva.models.KorisnikUsluge;
import rva.models.Usluga;

@Service
public interface UslugaService extends CrudService<Usluga> {
	
	List<Usluga> getUslugaByProvizija (double provizija);
	
	List<Usluga> getByForeignKey (KorisnikUsluge korisnik);
	List<Usluga> getByForeignKey (Filijala filijala);

}
