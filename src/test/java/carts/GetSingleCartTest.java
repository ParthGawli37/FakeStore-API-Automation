package carts;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GetSingleCartTest extends BaseTest {

    @Test
    public void getSingleCart() {

        Response response =
                given()
                .when()
                .get(CART_ENDPOINT + "/1");

        Assert.assertEquals(response.getStatusCode(), 200);

        Assert.assertNotNull(response.jsonPath().get("id"));
        Assert.assertNotNull(response.jsonPath().get("userId"));
        Assert.assertNotNull(response.jsonPath().get("products"));

        Assert.assertTrue(response.getTime() < 5000);
    }
}