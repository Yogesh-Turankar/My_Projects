package important_programs;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.concurrent.TimeUnit;

public class GetRequest {
	
	@Test
	public void TC_001() {
		given()
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()
			.statusCode(200)
			.assertThat().body("page", equalTo(2))
			.assertThat().body("per_page", equalTo(6))
			.assertThat().body("total_pages", equalTo(2))
			.assertThat().body("data[0].first_name", equalTo("Michael"))
			.header("Content-Type", "application/json; charset=utf-8")
			.and().time(lessThan(2500L))
			.body("data.first_name", hasItems("Michael", "Lindsay", "Tobias"))
			.log().body();		//Code To test multiple items
	}

}
