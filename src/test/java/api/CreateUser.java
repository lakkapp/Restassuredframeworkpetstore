package api;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import base.BaseTest;
import io.restassured.http.ContentType;
import payload.UserPayload;

public class CreateUser extends BaseTest {

    @Test
    public void createuser() {

        UserPayload userPayload = new UserPayload();

        userPayload.id = 420;
        userPayload.username = "testuser";
        userPayload.firstname = "Dheeraj";
        userPayload.lastname = "Koti";
        userPayload.email = "lakky@gmail.com";
        userPayload.password = "test123";
        userPayload.phone = "1234567890";
        userPayload.userStatus = "1";

        given()
            .contentType(ContentType.JSON)
            .body(userPayload)
        .when()
            .post("/user")
        .then()
            .statusCode(200);
    }
}