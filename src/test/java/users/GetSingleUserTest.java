package users;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GetSingleUserTest extends BaseTest {

    @Test
    public void getSingleUser() {

        Response response =
                given()
                .when()
                .get(USER_ENDPOINT + "/1");

        Assert.assertEquals(response.getStatusCode(), 200);

        Assert.assertNotNull(response.jsonPath().get("id"));
        Assert.assertNotNull(response.jsonPath().get("email"));
        Assert.assertNotNull(response.jsonPath().get("username"));

        Assert.assertTrue(response.getTime() < 5000);
    }
}