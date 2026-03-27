package mytests;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

public class PutDel {

	@Test
	public void testPut()
	{
		Map<String, Object> dataMap = new HashMap<String,Object>();
		dataMap.put("year", 2026);
		dataMap.put("price", 1300000);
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
			.put("/objects/ff8081819d150699019d29fbc1ae284f")
		.then()
			.statusCode(200)
			.log().all();	
	}
	
	@Test
	
	public void testPatch()
	{
		Map<String, Object> dataMap = new HashMap<String,Object>();
		dataMap.put("year", 2026);
		dataMap.put("price", 1300000);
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
			.patch("/objects/ff8081819d150699019d29fbc1ae284f")
		.then()
			.statusCode(200)
			.log().all();	
	}
	
	@Test
	public void testDelete()
	{
		
		baseURI= "https://api.restful-api.dev";
		
		given()	
		.when()
			.delete("/objects/ff8081819d150699019d2a7a9e6b2b54")
		.then()
			.statusCode(200)
			.log().all();	
	}
	
}
