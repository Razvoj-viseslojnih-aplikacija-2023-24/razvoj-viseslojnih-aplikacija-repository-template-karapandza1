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

import rva.models.Filijala;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class FilijalaControllerIntegrationTest {
	
	@Autowired
	TestRestTemplate template;
	
	int highestId;
	void createHighestId() {
		ResponseEntity<List<Filijala>> response = template
				.exchange("/filijala", HttpMethod.GET,null,new ParameterizedTypeReference<List<Filijala>>() {});
		ArrayList<Filijala> list = (ArrayList<Filijala>) response.getBody();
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
	void testGetAllFilijale() {
		ResponseEntity<List<Filijala>> response = template
				.exchange("/filijala", HttpMethod.GET, null, new ParameterizedTypeReference<List<Filijala>>() {});
		int statusCode = response.getStatusCode().value();
		List<Filijala> filijale = response.getBody();
		
		assertEquals(200,statusCode);
		assertTrue(!filijale.isEmpty());
	}
	
	@Test
	@Order(2)
	void testGetFilijaleById() {
		
		int id = 1;
		ResponseEntity<Filijala> response = template
				.exchange("/filijala/id/"+id, HttpMethod.GET, null, Filijala.class);
		assertEquals(200,response.getStatusCode().value());
		assertTrue(response.getBody() instanceof Filijala);
		assertEquals(id,response.getBody().getId());
	}
	
	
	@Test
	@Order(3)
	void testGetFilijaleBySef() {
		boolean posedujeSef = true;
		ResponseEntity<List<Filijala>> response = template
				.exchange("/filijala/posedujeSef/"+posedujeSef, HttpMethod.GET,null, new ParameterizedTypeReference<List<Filijala>>() {});
		List<Filijala> filijale = response.getBody();
		
		assertEquals(200,response.getStatusCode().value());
		assertTrue(!filijale.isEmpty());
		for(Filijala f: filijale) {
			assertTrue(f.isPosedujeSef());
		}
	}
	
	@Test
	@Order(4)
	void testCreateFilijala() {
		
		Filijala f = new Filijala();
		f.setAdresa("POST Zeleznicka 2");
		f.setBrojPultova(3);
		f.setPosedujeSef(true);
		
		HttpEntity<Filijala> entity = new HttpEntity<Filijala>(f);
		createHighestId();
		ResponseEntity<Filijala> response = template
				.exchange("/filijala", HttpMethod.POST, entity, Filijala.class);
		
		assertEquals(201,response.getStatusCode().value());
		assertEquals("/filijala/id/"+highestId, response.getHeaders().getLocation().getPath());
		
		assertEquals(f.getAdresa(), response.getBody().getAdresa());
		assertEquals(f.getBrojPultova(), response.getBody().getBrojPultova());
		assertEquals(f.isPosedujeSef(), response.getBody().isPosedujeSef());
	}
	
	@Test
	@Order(5)
	void testUpdateFilijala() {
		
		Filijala f = new Filijala();
		f.setAdresa("PUT Zeleznicka 2");
		f.setBrojPultova(3);
		f.setPosedujeSef(true);
		
		HttpEntity<Filijala> entity = new HttpEntity<Filijala>(f);
		getHighestId();
		ResponseEntity<Filijala> response = template
				.exchange("/filijala/id/"+highestId, HttpMethod.PUT, entity, Filijala.class);
		
		assertEquals(200, response.getStatusCode().value());
		
		assertEquals(f.getAdresa(), response.getBody().getAdresa());
		assertEquals(f.getBrojPultova(), response.getBody().getBrojPultova());
		assertEquals(f.isPosedujeSef(), response.getBody().isPosedujeSef());
	}
	
	@Test
	@Order(6)
	void testDeleteFilijala() {
		getHighestId();
		ResponseEntity<String> response = template.exchange("/filijala/id/"+highestId, HttpMethod.DELETE, null, String.class);
		assertEquals(200, response.getStatusCode().value());
		assertTrue(response.getBody().contains("has been deleted"));
	}
	
	@Test
	@Order(7)
	void testGetFilijaleByBanke() {
		int foreignKey = 1;
		ResponseEntity<List<Filijala>> response = template
				.exchange("/filijala/banka/"+foreignKey, HttpMethod.GET,null, new ParameterizedTypeReference<List<Filijala>>() {});
		List<Filijala> filijale = response.getBody();
		assertEquals(200,response.getStatusCode().value());
		assertTrue(!filijale.isEmpty());
		for(Filijala f: filijale) {
			assertTrue(f.getBanka().getId()==foreignKey);
		}
	}

}
