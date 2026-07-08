package api;

import org.testng.annotations.Test;

import base.BaseTest;

import static io.restassured.RestAssured.*;

public class GetUser extends BaseTest {

    @Test
    public void getuser() {

        given()
            .pathParam("username", "testuser")
        .when()
            .get("/user/{username}")
        .then()
            .log().all()
            .statusCode(200);
    }
}