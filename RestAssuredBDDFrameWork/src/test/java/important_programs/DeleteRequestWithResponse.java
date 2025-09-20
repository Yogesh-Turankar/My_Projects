package important_programs;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class DeleteRequestWithResponse {
	
	@Test
	public void TC_001() {
		RestAssured.baseURI="http://dummy.restapiexample.com/public/api/v1";
		RestAssured.basePath="/delete/"+RestUtils.ID();
		
		Response response=			//created Response object to check message in body
		given()						//all code stored inside response object, till .extract().response() line
		.when()
			.delete()
			
		.then()
			.statusCode(anyOf(is(200), is(204)))
			.log().all()
			.extract().response();	//when creating response object, at end add this command
		
		String jsonAsString = response.asString();	//convert json response to String
		Assert.assertTrue(jsonAsString.contains("Successfully! Record has been deleted"));
	}

}
