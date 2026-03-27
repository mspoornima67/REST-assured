package mytests;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;

import org.testng.annotations.Test;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class JSONSchemaValidator {

	@Test
	public void testGet()
	{
		baseURI= "https://api.restful-api.dev";
		given().
		when().
			get("/objects").
		then().
		assertThat().body(matchesJsonSchemaInClasspath("Schema.json")).
			statusCode(200);
	}
}
