package com.DummyAPI;

import org.testng.annotations.Test;

import com.Resource.Constants;

import io.restassured.module.jsv.JsonSchemaValidator;

import static io.restassured.RestAssured.*;
import java.io.File;

public class Schema_Validation {

	@Test
	public void TC_001() {
		File file = new File(System.getProperty("user.dir")+"\\TestData\\JsonShema.json");
		
		given()
		.when()
		.get(Constants.baseURI)
		.then()
		.assertThat()
		.body(JsonSchemaValidator.matchesJsonSchema(file))
		.statusCode(200);		
	}
}
