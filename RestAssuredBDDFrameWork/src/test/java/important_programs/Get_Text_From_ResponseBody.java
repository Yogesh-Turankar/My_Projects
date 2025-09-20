package important_programs;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import javax.mail.internet.ContentType;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Get_Text_From_ResponseBody {
	
	@Test
	public void TC_001() {
		
		Response response=
		given()
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()
			.statusCode(200)
			.extract().response();
		
		String jsonString = response.path("data[0].email").toString();
		System.out.println(jsonString);
		Assert.assertEquals("michael.lawson@reqres.in", jsonString);
	}

}
