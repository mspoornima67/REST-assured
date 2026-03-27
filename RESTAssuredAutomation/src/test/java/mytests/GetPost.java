package mytests;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class GetPost {

	@Test
	public void testGet()
	{
		baseURI= "https://api.restful-api.dev";
		given().
		when().
			get("/objects").
		then().
			statusCode(200).
			body("[1].name",equalTo("Apple iPhone 12 Mini, 256GB, Blue")).
			body("name", hasItems("Apple iPhone 12 Pro Max", "Apple iPhone 11, 64GB"));
			
	}
	
	@Test
	public void testPost()
	{
		Map<String, Object> dataMap = new HashMap<String,Object>();
		dataMap.put("year", 2026);
		dataMap.put("price", 1200000);
		dataMap.put("CPU model", "ABC");
		dataMap.put("Hard disk size", "1 TB");
		
		Map<String, Object> mainMap = new HashMap<String,Object>();
		mainMap.put("name", "Samsung");
		mainMap.put("data", dataMap);
		
		baseURI= "https://api.restful-api.dev";
		
		given()
			.header("Content-Type", "application/json")
			.body(mainMap)
			.log().all()
			
		.when()
			.post("/objects")
		.then()
			.statusCode(200)
			.log().all();	
	}
	
}
