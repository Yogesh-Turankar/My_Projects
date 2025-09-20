package com.DummyAPI;

import java.util.LinkedHashMap;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import com.Resource.Constants;
import com.Resource.TestData;
import com.Utility.ObjectRepo;
import com.aventstack.extentreports.Status;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PostRequest {

	LinkedHashMap<String, String> map=new LinkedHashMap<>();
	static int index;
	static int id;
	@BeforeClass
	public void TestBody() {
		map.put("name", TestData.Name());
		map.put("email", TestData.Email());
		map.put("gender", TestData.Gender());
		map.put("status", TestData.Status());
	}
	
	@Test
	public void TC_001() {
		
		Response res =
				given()
				.contentType(ContentType.JSON)
				.body(map)
				.when()
				.post(Constants.baseURI)
				.then()
				.assertThat()
				.statusCode(201)
				.and()
				.contentType(ContentType.JSON)
				.and()
				.time(lessThan(2000L))
				.and()
				.body("name", equalTo(map.get("name")))
				.and()
				.body("email", equalTo(map.get("email")))
				.and()
				.body("gender", equalTo(map.get("gender")))
				.and()
				.body("status", equalTo(map.get("status")))
				.extract().response();
		
		id=res.path("id");
		index=id-1;
		ObjectRepo.test.log(Status.INFO, res.asString());		
	}
	
	@Test
	public void TC_002() {
		Response res =
				given()
				.when()
				.get(Constants.baseURI)
				.then()
				.assertThat()
				.statusCode(200)
				.and()
				.time(lessThan(2000L))				
				.and()
				.body("name["+index+"]", equalTo(map.get("name")))
				.and()
				.body("email["+index+"]", equalTo(map.get("email")))
				.and()
				.body("gender["+index+"]", equalTo(map.get("gender")))
				.and()
				.body("status["+index+"]", equalTo(map.get("status")))
				.extract().response();
		
		ObjectRepo.test.log(Status.INFO, res.asString());		
		
	}
}
