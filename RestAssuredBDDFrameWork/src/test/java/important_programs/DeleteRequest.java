package important_programs;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class DeleteRequest {
	
	@Test
	public void TC_001() {
		RestAssured.baseURI="https://reqres.in/api";
		RestAssured.basePath="/users/"+RestUtils.ID();
		
		given()
		.when()
			.delete()
			
		.then()
			.statusCode(anyOf(is(200), is(204)))
			.log().all();			
	}

}
