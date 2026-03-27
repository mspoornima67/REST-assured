package mytests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

public class GetAndPostExamples {
	
	@Test
	
	public void testGet()
	{
		baseURI= "https://api.restful-api.dev";
		given().
		when().
			get("/objects").
		then().
			statusCode(200).
			log().all().
			body("[0].id", notNullValue()).
	        body("[0].name", notNullValue()).
			body("[1].name",equalTo("Apple iPhone 12 Mini, 256GB, Blue")).
			body("name",hasItems("Apple iPhone 12 Mini, 256GB, Blue","Apple iPhone 12 Pro Max"));
	}
	
	@Test
    public void testPost() {

        // ✅ Base URI must be set
        baseURI = "https://api.restful-api.dev";

        // 🔹 Inner JSON (data)
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("year", 2026);
        dataMap.put("price", 25000);
        dataMap.put("CPU model", "Intel Core i9");
        dataMap.put("Hard disk size", "1 TB");

        // 🔹 Outer JSON
        Map<String, Object> mainMap = new HashMap<>();
        mainMap.put("name", "Samsung");
        mainMap.put("data", dataMap);

        // 🔥 API call
        given()
            .header("Content-Type", "application/json")
            .body(mainMap)
            .log().all()              // 👈 prints request JSON
        .when()
            .post("/objects")
        .then()
            .statusCode(200)         // sometimes API returns 201
            .log().all();            // 👈 prints response
    }
}



