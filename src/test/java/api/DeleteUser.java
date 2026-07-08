package api;

import org.testng.annotations.Test;

import base.BaseTest;

import static io.restassured.RestAssured.*;

public class DeleteUser extends BaseTest {
@Test
public void deleteuser() {
	given().pathParam("username", "testuser").when().delete("/user/{username}").then().statusCode(200);
}
}