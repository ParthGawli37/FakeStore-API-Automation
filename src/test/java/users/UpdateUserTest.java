package users;

import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class UpdateUserTest extends BaseTest {

    @Test
    public void updateUser() {

        String requestBody = "{"
                + "\"email\":\"updated@test.com\","
                + "\"username\":\"updateduser\","
                + "\"password\":\"updated123\""
                + "}";

        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                .when()
                        .put(USER_ENDPOINT + "/1");
        
        System.out.println(response.asPrettyString());

//        Assert.assertEquals(response.getStatusCode(), 200);
//        Assert.assertNotNull(response.jsonPath().get("id"));
    }
}