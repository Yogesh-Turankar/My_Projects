package important_programs;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

import static io.restassured.RestAssured.*;


public class Compare_Response_with_file {

	String URL ="https://reqres.in/api/users?page=2";
	
	@Test
	public void TC_001() throws IOException {
		File file = new File(System.getProperty("user.dir")+"/TestData/Test.JSON");
		String fileContent = FileUtils.readFileToString(file);		
		JsonPath expected = new JsonPath(fileContent);
		
		given()
		.when()
		.get(URL)
		.then()
		.statusCode(200)
		.log().body()
		.body("", equalTo(expected.getMap("")));
		
	}
}
