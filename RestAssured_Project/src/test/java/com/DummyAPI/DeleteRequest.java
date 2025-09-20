package com.DummyAPI;

import org.testng.annotations.Test;

import com.Resource.Constants;

import static io.restassured.RestAssured.*;

public class DeleteRequest {

	@Test
	public void TC_001() {
		
		given()
		.when()
		.delete(Constants.baseURI+"/"+""+PostRequest.id+"")
		.then()
		.statusCode(200);
			
	}
}
