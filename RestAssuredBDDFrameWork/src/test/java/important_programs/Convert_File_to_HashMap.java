package important_programs;

import java.io.File;
import java.util.Map;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class Convert_File_to_HashMap {	//Converting data from file to HashMap, Requires JackSon Dependency
	
	public Map<String, Object> TestData() throws Exception {
		File file = new File(System.getProperty("user.dir")+"/TestData/Test.JSON");
		
		ObjectMapper mapper = new ObjectMapper();
		
		Map<String, Object> userData = mapper.readValue(file, new TypeReference<Map<String,Object>>() {});
		
		return userData;
	}
	
	
	@Test
	public void TC_001() throws Exception {
		given()
		.when().get("https://reqres.in/api/users?page=2")
		.then()
		.statusCode(200)
		.body("", equalTo(TestData()));
	}
}
