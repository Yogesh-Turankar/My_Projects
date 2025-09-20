package important_programs;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class BasicAuthentication {
	
	@Test
	public void auth() {
		
		Response response=
		given()
		.auth()
		.preemptive()
		.basic("postman", "password")
		.when()
			.get("https://postman-echo.com/basic-auth")
		.then()
			.statusCode(200)
			.log().all()
			.extract().response();
		
		String jsonToString = response.asString();
		Assert.assertTrue(jsonToString.contains("authenticated"));
	}

}
