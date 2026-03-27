package mytests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Map;
public class TestsOnLocalAPI {

	@Test
	public void get()
	{
		baseURI= "http://localhost:3000/";
		given()
		.when()
		.get("/users")
		.then()
		.statusCode(200)
		.log().all();
	}
	
	@Test
	public void post()
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("firstName", "Bala Murugan");
		map.put("lastName", "M");
		map.put("subjectId", 1);
		
		baseURI= "http://localhost:3000/";
		given()
		.header("Content-Type","application/json")
		.body(map)
		.log().all()
		
		.when()
		.post("/users")
		
		.then()
		.statusCode(201)
		.log().all();
	}
	
	@Test
	public void put()
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("firstName", "Bala");
		map.put("lastName", "KM");
		map.put("subjectId", 2);
		
		baseURI= "http://localhost:3000/";
		given()
		.header("Content-Type","application/json")
		.body(map)
		.log().all()
		
		.when()
		.put("/users/5")
		
		.then()
		.statusCode(200)
		.log().all();
	}
	
	@Test
	public void patch()
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("lastName", "Mari");
		
		baseURI= "http://localhost:3000/";
		given()
		.header("Content-Type","application/json")
		.body(map)
		.log().all()
		
		.when()
		.patch("/users/5")
		
		.then()
		.statusCode(200)
		.log().all();
	}
	
	@Test
	public void delete()
	{
		
		baseURI= "http://localhost:3000/";
		given()
		
		.when()
		.delete("/subjects/2")
		
		.then()
		.statusCode(200)
		.log().all();
	}
}
