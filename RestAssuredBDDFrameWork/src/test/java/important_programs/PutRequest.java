package important_programs;

import java.util.HashMap;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PutRequest {
	
	public static HashMap<String, String> map = new HashMap<String, String>();
	
	@BeforeClass
	public void putData() {
		map.put("name", RestUtils.name());
		map.put("job", RestUtils.Job());
		
		RestAssured.baseURI="https://reqres.in/api";
		RestAssured.basePath="/users/"+RestUtils.ID();
	}
	
	@Test
	public void TC_001() {
		
		given()
			.contentType(ContentType.JSON)
			.body(map)
		
		.when()
			.put()
			
		.then()
		.statusCode(200)
		.and()
		.assertThat().body("name", equalTo(map.get("name")))
		.and()
		.assertThat().body("job", equalTo(map.get("job")))
		.log().all();
		
	}

}
