package important_programs;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class PostRequest {
	
	public static HashMap<String, String> map = new HashMap<String, String>();
	
	@BeforeClass
	public void postData() {
		map.put("name", RestUtils.name());
		map.put("job", RestUtils.Job());
		
		RestAssured.baseURI="https://reqres.in/api";
		RestAssured.basePath="/users";
	}
	
	@Test
	public void TC_001() {
		given()
		.contentType("application/json")
		.body(map)
		
		.when()
			.post()
			
		.then()
			.statusCode(201)
			.and()
			.body("name", equalTo(map.get("name")))
			.and()
			.body("job", equalTo(map.get("job")))
			.log().body();			
	}

}
