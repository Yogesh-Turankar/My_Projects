package important_programs;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Get_Text_From_ResponseBody2 {
	
	@Test
	public void TC_001() {
		
		Response response=
		given()
		.when()
			.get("https://gorest.co.in/public/v2/users")
		.then()
			.statusCode(200)
			.extract().response();
		
		String jsonString = response.path("[0].name");
		System.out.println(jsonString);
	}

}
