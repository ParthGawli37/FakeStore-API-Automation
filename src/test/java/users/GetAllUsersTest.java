package users;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GetAllUsersTest extends BaseTest {

    @Test
    public void getAllUsers() {

        Response response =
                given()
                .when()
                .get(USER_ENDPOINT);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.getTime() < 5000);
        Assert.assertNotNull(response.jsonPath().get("[0].id"));
    }
}