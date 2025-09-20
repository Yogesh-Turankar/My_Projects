package important_programs;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

public class Store_Response_in_List {
	@Test
	public void demo1() {
		
		Response response =
		given()
		.when()
		.get("https://gorest.co.in/public/v2/users")
		.then()
		.statusCode(200)
		.extract().response();
		
		String jsonString=response.body().asString();
		System.out.println(jsonString);
		Assert.assertTrue(jsonString.contains("gender"));
		List<String> list = response.jsonPath().getList("name");
		System.out.println(list);
	}

}
