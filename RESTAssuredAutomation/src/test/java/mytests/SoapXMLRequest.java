package mytests;

import org.apache.commons.io.IOUtils;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.RestAssured.baseURI;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class SoapXMLRequest {
	
	@Test
	public void validateSoapXML() throws IOException
	{
		File  file = new File ("./SoapRequest/Add.xml");
		
		if(file.exists()){
			System.out.println("File Exists");
		}
		
		FileInputStream fileInputStream = new FileInputStream(file);
		
		String requestBody = IOUtils.toString(fileInputStream, "UTF-8");
		
		baseURI = "http://www.dneonline.com/"; 
		given()
		.header("Content-Type","text/xml")
		.body(requestBody)
		
		.when()
		.post("/calculator.asmx")
		
		.then()
		.statusCode(200)
		.log().all();
		
	}

}
