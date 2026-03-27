package mytests;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

public class PutPatchDeleteExamples {
	
	@Test
	public void testPut() {

        // ✅ Base URI must be set
        baseURI = "https://api.restful-api.dev";

        // 🔹 Inner JSON (data)
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("year", 20261);
        dataMap.put("price", 250001);
        dataMap.put("CPU model", "Intel Core i91");
        dataMap.put("Hard disk size", "1 TB1");

        // 🔹 Outer JSON
        Map<String, Object> mainMap = new HashMap<>();
        mainMap.put("name", "Samsungg");
        mainMap.put("data", dataMap);

        // 🔥 API call
        given()
            .header("Content-Type", "application/json")
            .body(mainMap)
            .log().all()              // 👈 prints request JSON
        .when()
            .put("/objects/ff8081819cd4022c019cfbc3bba43cc5")
        .then()
            .statusCode(200)         // sometimes API returns 201
            .log().all();            // 👈 prints response
    }
	
	@Test
	public void testPatch() {

        // ✅ Base URI must be set
        baseURI = "https://api.restful-api.dev";

        // 🔹 Inner JSON (data)
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("year", 1);
        dataMap.put("price", 2);
        dataMap.put("CPU model", "3");
        dataMap.put("Hard disk size", "4");

        // 🔹 Outer JSON
        Map<String, Object> mainMap = new HashMap<>();
        mainMap.put("name", "Sam");
        mainMap.put("data", dataMap);

        // 🔥 API call
        given()
            .header("Content-Type", "application/json")
            .body(mainMap)
            .log().all()              // 👈 prints request JSON
        .when()
            .patch("/objects/ff8081819cd4022c019cfbc3bba43cc5")
        .then()
            .statusCode(200)         // sometimes API returns 201
            .log().all();            // 👈 prints response
    }

}
