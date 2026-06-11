package users;

import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class CreateUserTest extends BaseTest {

    @Test
    public void createUser() {

        String requestBody = "{"
                + "\"email\":\"test@test.com\","
                + "\"username\":\"testuser\","
                + "\"password\":\"password123\""
                + "}";

        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                .when()
                        .post(USER_ENDPOINT);

        Assert.assertTrue(
                response.getStatusCode() == 200
                || response.getStatusCode() == 201);
        Assert.assertNotNull(response.jsonPath().get("id"));
    }
}