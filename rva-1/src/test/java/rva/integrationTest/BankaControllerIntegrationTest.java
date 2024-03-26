package rva.integrationTest;

import static org.junit.jupiter.api.Assertions.*;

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

import rva.models.Banka;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BankaControllerIntegrationTest {
	
	@Autowired
	TestRestTemplate template;
	
	int highestId;
	void createHighestId() {
		ResponseEntity<List<Banka>> response = template
				.exchange("/banka", HttpMethod.GET,null,new ParameterizedTypeReference<List<Banka>>() {});
		ArrayList<Banka> list = (ArrayList<Banka>) response.getBody();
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
	void testGetAllBanke() {
		ResponseEntity<List<Banka>> response = template
				.exchange("/banka", HttpMethod.GET, null, new ParameterizedTypeReference<List<Banka>>() {});
		int statusCode = response.getStatusCode().value();
		List<Banka> banke = response.getBody();
		
		assertEquals(200,statusCode);
		assertTrue(!banke.isEmpty());
	}
	
	@Test
	@Order(2)
	void testGetBankeById() {
		int id = 1;
		ResponseEntity<Banka> response = template
				.exchange("/banka/id/"+id, HttpMethod.GET, null, Banka.class);
		assertEquals(200,response.getStatusCode().value());
		assertTrue(response.getBody() instanceof Banka);
		assertEquals(id,response.getBody().getId());
	}

	@Test
	@Order(3)
	void testGetBankeByNaziv() {
		String naziv = "Banka";
		ResponseEntity<List<Banka>> response = template
				.exchange("/banka/naziv/"+naziv, HttpMethod.GET,null, new ParameterizedTypeReference<List<Banka>>() {});
		List<Banka> banke= response.getBody();
		
		assertEquals(200,response.getStatusCode().value());
		assertTrue(!banke.isEmpty());
		for(Banka b: banke) {
			assertTrue(b.getNaziv().contains(naziv));
		}
	}
	
	@Test
	@Order(4)
	void testCreateBanka() {
		
		Banka b = new Banka();
		b.setNaziv("POST Naziv");
		b.setKontakt("POST Kontakt");
		b.setPib(448110);
		
		HttpEntity<Banka> entity = new HttpEntity<Banka>(b);
		createHighestId();
		ResponseEntity<Banka> response = template
				.exchange("/banka", HttpMethod.POST, entity, Banka.class);
		
		assertEquals(201,response.getStatusCode().value());
		assertEquals("/banka/id/"+highestId, response.getHeaders().getLocation().getPath());
		
		assertEquals(b.getNaziv(), response.getBody().getNaziv());
		assertEquals(b.getPib(), response.getBody().getPib());
		assertEquals(b.getKontakt(), response.getBody().getKontakt());
	}
	
	@Test
	@Order(5)
	void testUpdateBanka() {
		Banka b = new Banka();
		b.setNaziv("PUT Naziv");
		b.setKontakt("PUT Kontakt");
		b.setPib(448110);
		
		HttpEntity<Banka> entity = new HttpEntity<Banka>(b);
		getHighestId();
		ResponseEntity<Banka> response = template
				.exchange("/banka/id/"+highestId, HttpMethod.PUT, entity, Banka.class);
		
		assertEquals(200, response.getStatusCode().value());
		
		assertEquals(b.getNaziv(), response.getBody().getNaziv());
		assertEquals(b.getPib(), response.getBody().getPib());
		assertEquals(b.getKontakt(), response.getBody().getKontakt());
	}
	
	@Test
	@Order(6)
	void testDeleteFilijala() {
		getHighestId();
		ResponseEntity<String> response = template.exchange("/banka/id/"+highestId, HttpMethod.DELETE, null, String.class);
		assertEquals(200, response.getStatusCode().value());
		assertTrue(response.getBody().contains("has been deleted"));
	}
	
	}
