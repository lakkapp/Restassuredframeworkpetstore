package com.api.tests;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class LoginAPITest {

	@Test(description="verify if login API is workin....")
	public void LoginTest() {
		//RestAssured.baseURI="petstore.swagger.io/v2 ";
	//RequestSpecification x = RestAssured.given();
	//RequestSpecification y = x.header("content-type", "application/json");
	//y.body(null)
	
	RestAssured.baseURI = "https://petstore.swagger.io/v2";

	RestAssured.given()
	    .queryParam("username", "user1")
	    .queryParam("password", "password1")
	.when()
	    .get("/user/login")
	.then()
	    .statusCode(200);
	    }
	
	
}
