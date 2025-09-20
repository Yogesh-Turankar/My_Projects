package practice1;

import org.json.JSONObject;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.ArrayList;
import java.util.HashMap;

public class PostRequest {
	String load;
	JSONObject json;
	@BeforeClass
	public void postData() {
		load="{\"name\":\"Jason\",\"job\":\"Painter\"}";
		json = new JSONObject(load);
		RestAssured.baseURI="https://reqres.in/api";
		RestAssured.basePath="/users";
		ArrayList<HashMap<String, String>> list = new ArrayList<HashMap<String,String>>(); 
		HashMap<String, String> map = new HashMap<String, String>();
		list.add(map);
	}
	
	@Test
	public void TC_001() {
		given()
		.contentType("application/json")
		.body(load)
		
		.when()
			.post()
			
		.then()
			.statusCode(201)
			.and()
			.body("name", equalTo("Jason")).log().body()
			.and()
			.body("job", equalTo("Painter"));	
		
	}
	
	  

}
