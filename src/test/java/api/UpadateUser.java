package api;

import org.testng.annotations.Test;

import base.BaseTest;
import payload.UserPayload;
import static io.restassured.RestAssured.*;

public class UpadateUser extends BaseTest {
@Test
public void updateuser() {
	UserPayload userPayload = new UserPayload();
	userPayload.firstname="Shreyas";
	given().contentType("Content-Type.jason").pathParam("username", "testuser").body(userPayload).when().put("/user/{username}").then().statusCode(200);
}
}
