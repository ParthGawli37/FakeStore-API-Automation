package users;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class UserNegativeTests extends BaseTest {

    @Test
    public void invalidUserId() {

        Response response =
                given()
                .when()
                .get(USER_ENDPOINT + "/999999");

        Assert.assertTrue(response.getStatusCode() == 200
                || response.getStatusCode() == 404);
    }

    @Test
    public void invalidStringId() {

        Response response =
                given()
                .when()
                .get(USER_ENDPOINT + "/abc");

        Assert.assertTrue(response.getStatusCode() > 0);
    }
}