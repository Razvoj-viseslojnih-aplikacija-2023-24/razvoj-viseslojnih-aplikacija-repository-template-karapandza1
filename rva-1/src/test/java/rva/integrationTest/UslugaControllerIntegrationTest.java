package rva.integrationTest;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import rva.models.Usluga;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UslugaControllerIntegrationTest {
	
	@Autowired
	TestRestTemplate template;
	
	int highestId;
	void createHighestId() {
		ResponseEntity<List<Usluga>> response = template.
				exchange("/usluga", HttpMethod.GET,null,new ParameterizedTypeReference<List<Usluga>>() {});
		ArrayList<Usluga> list = (ArrayList<Usluga>) response.getBody();
		for(int i=0;i<list.size();i++) {
			if(highestId<=list.get(i).getId()) {
				highestId = list.get(i).getId()+1;			}
		}
		
		
	}
	void getHighestId() {
		createHighestId();
		highestId--;
	}

	@Test
	@Order(1)
	void testGetAllUsluge() {
		ResponseEntity<List<Usluga>> response = template
				.exchange("/usluga", HttpMethod.GET,null,new ParameterizedTypeReference<List<Usluga>>() {});
		int statusCode = response.getStatusCode().value();
		List<Usluga> usluge = response.getBody();
		
		assertEquals(200,statusCode);
		assertTrue(!usluge.isEmpty());
	}

	@Test
	@Order(2)
	void testGetUslugeById() {
		
		int id = 1;
		ResponseEntity<Usluga> response = template
				.exchange("/usluga/id/"+id, HttpMethod.GET, null, Usluga.class);
		assertEquals(200,response.getStatusCode().value());
		assertTrue(response.getBody() instanceof Usluga);
		assertEquals(id,response.getBody().getId());
	}
	
	@Test
	@Order(3)
	void testGetUslugeByProvizija() {
		double provizija = 1.5;
		ResponseEntity<List<Usluga>> response = template
				.exchange("/usluga/provizija/"+provizija, HttpMethod.GET,null, new ParameterizedTypeReference<List<Usluga>>() {});
		List<Usluga> usluge = response.getBody();
		
		assertEquals(200,response.getStatusCode().value());
		assertTrue(!usluge.isEmpty());
		for(Usluga u: usluge) {
			assertTrue(u.getProvizija()>provizija);
		}
	}
	
	@Test
	@Order(4)
	void testCreateUsluga() {
		
		Usluga usluga = new Usluga();
		usluga.setNaziv("POST naziv");
		usluga.setOpisUsluge("POST opisUsluge");
		usluga.setProvizija(2.3);
		Date date = new Date();
		
		usluga.setDatumUgovora(date);
		
		HttpEntity<Usluga> entity = new HttpEntity<Usluga>(usluga);
		createHighestId();
		ResponseEntity<Usluga> response = template
				.exchange("/usluga", HttpMethod.POST, entity, Usluga.class);
		
		assertEquals(201,response.getStatusCode().value());
		assertEquals("/usluga/id/"+highestId, response.getHeaders().getLocation().getPath());
		
		assertEquals(usluga.getNaziv(), response.getBody().getNaziv());
		assertEquals(usluga.getProvizija(), response.getBody().getProvizija());
		assertEquals(usluga.getOpisUsluge(), response.getBody().getOpisUsluge());
		assertEquals(usluga.getDatumUgovora(),response.getBody().getDatumUgovora());
	}
	
	@Test
	@Order(5)
	void testUpdateUsluga() {
		
		Usluga usluga = new Usluga();
		usluga.setNaziv("PUT naziv");
		usluga.setOpisUsluge("PUT opisUsluge");
		usluga.setProvizija(2.3);
		Date date = new Date();
		
		usluga.setDatumUgovora(date);
		
		HttpEntity<Usluga> entity = new HttpEntity<Usluga>(usluga);
		getHighestId();
		ResponseEntity<Usluga> response = template
				.exchange("/usluga/id/"+highestId, HttpMethod.PUT, entity, Usluga.class);
		
		assertEquals(200, response.getStatusCode().value());
		
		assertEquals(usluga.getNaziv(), response.getBody().getNaziv());
		assertEquals(usluga.getProvizija(), response.getBody().getProvizija());
		assertEquals(usluga.getOpisUsluge(), response.getBody().getOpisUsluge());
		assertEquals(usluga.getDatumUgovora(),response.getBody().getDatumUgovora());
		
	}
	
	@Test
	@Order(6)
	void testDeleteUsluga() {
		getHighestId();
		ResponseEntity<String> response = template.exchange("/usluga/id/"+highestId, HttpMethod.DELETE, null, String.class);
		assertEquals(200, response.getStatusCode().value());
		assertTrue(response.getBody().contains("has been deleted"));
	}
	
	
	@Test
	@Order(7)
	void testGetUslugeByKorisnici() {
		int foreignKey = 1;
		ResponseEntity<List<Usluga>> response = template
				.exchange("/usluga/korisnikUsluge/"+foreignKey, HttpMethod.GET, null, new ParameterizedTypeReference<List<Usluga>>() {});
		
		int statusCode = response.getStatusCode().value();
		List<Usluga> usluge = response.getBody();
		
		assertEquals(200,statusCode);
		assertNotNull(usluge.get(0));
		for(Usluga u: usluge) {
			assertTrue(u.getKorisnik().getId()==foreignKey);
		}
	}
	
	@Test
	@Order(8)
	void testGetUslugeByFilijale() {
		int foreignKey = 1;
		ResponseEntity<List<Usluga>> response = template
				.exchange("/usluga/filijala/"+foreignKey, HttpMethod.GET,null, new ParameterizedTypeReference<List<Usluga>>() {});
		List<Usluga> usluge = response.getBody();
		assertEquals(200,response.getStatusCode().value());
		assertTrue(!usluge.isEmpty());
		for(Usluga u: usluge) {
			assertTrue(u.getFilijala().getId()==foreignKey);
		}
	}
	
	
	
	
	
}
