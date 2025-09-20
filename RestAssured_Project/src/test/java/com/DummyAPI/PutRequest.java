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

public class PutRequest {

	LinkedHashMap<String, String> map=new LinkedHashMap<>();
	static int index;
	@BeforeClass
	public void TestBody() {
		map.put("name", TestData.Name());
		map.put("email", TestData.Email());
		map.put("gender", TestData.Gender());
		map.put("status", TestData.Status());
	}
	
	@Test
	public void TC_001() {
		Response res=
				given()
				.contentType(ContentType.JSON)
				.body(map)
				.when()
				.put(Constants.baseURI+"/"+""+PostRequest.id+"")
				.then()
				.statusCode(200)
				.assertThat()
				.body("name", equalTo(map.get("name")))
				.body("email", equalTo(map.get("email")))
				.time(lessThan(2000L))
				.extract().response();
		
		
		ObjectRepo.test.log(Status.INFO, res.asString());
	}
}
