package carts;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GetAllCartsTest extends BaseTest {

    @Test
    public void getAllCarts() {

        Response response =
                given()
                .when()
                .get(CART_ENDPOINT);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.getTime() < 5000);
        Assert.assertNotNull(response.jsonPath().get("[0].id"));
    }
}