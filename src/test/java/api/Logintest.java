package api;

import org.testng.annotations.Test;

import base.BaseTest;

import static io.restassured.RestAssured.*;

public class Logintest extends BaseTest {
	@Test
public void logintest() {
	given().queryParam("username","testuser").queryParams("password", "test123").when().get("user/login")
	.then().statusCode(200);
}
}
