package carts;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class DeleteCartTest extends BaseTest {

    @Test
    public void deleteCart() {

        Response response =
                given()
                .when()
                        .delete(CART_ENDPOINT + "/1");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().get("id"));
    }
}