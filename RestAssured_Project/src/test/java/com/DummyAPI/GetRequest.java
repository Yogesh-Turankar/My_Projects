package com.DummyAPI;

import org.apache.commons.io.FileUtils;
import org.testng.annotations.Test;

import com.Resource.Constants;
import com.Utility.ObjectRepo;
import com.aventstack.extentreports.Status;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.File;


public class GetRequest {

		
	@Test
	public void TC_001() throws Exception {
				
		File file = new File(System.getProperty("user.dir")+"/TestData/Testdata.json");
		String fileContent=FileUtils.readFileToString(file);
		JsonPath exp = new JsonPath(fileContent);
				Response res=
				given()
				.when()
				.get(Constants.baseURI)
				.then()
				.statusCode(200)
				.and()
				.assertThat()
				.body("", equalTo(exp.getList("")))
				.body("", hasSize(10))
				.extract().response();
				
				ObjectRepo.test.log(Status.INFO, res.body().asString());				
	}
	
	@Test
	public void TC_002() {
		
		given()
		.when()
		.get(Constants.baseURI)
		.then()
		.statusCode(200).and()
		.assertThat()
		.body("name[0]", equalTo("Mrs. Bilva Bhattacharya"))
		.and()
		.body("email[0]", equalTo("bilva_bhattacharya_mrs@will.org"))
		.and()
		.body("gender[0]", equalTo("female"))
		.time(lessThan(2000L));			
	}
	

	@Test	//Get single user
	public void TC_003() {
		Response res=
		given().param("id", 2)
		.when()
		.get(Constants.baseURI)
		.then()
		.statusCode(200).and()
		.assertThat()
		.body("name[0]", equalTo("Ananta Bharadwaj"))
		.and()
		.body("email[0]", equalTo("ananta_bharadwaj@skiles.info"))
		.and()
		.body("gender[0]", equalTo("male"))
		.time(lessThan(2000L))
		.extract().response();		
		ObjectRepo.test.log(Status.INFO, res.asString());
	}
	
}
