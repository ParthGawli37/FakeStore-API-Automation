package carts;

import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class UpdateCartTest extends BaseTest {

    @Test
    public void updateCart() {

        String requestBody = "{"
                + "\"userId\":38,"
                + "\"products\":[{"
                + "\"productId\":1,"
                + "\"quantity\":5"
                + "}]"
                + "}";

        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                .when()
                        .put(CART_ENDPOINT + "/1");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().get("id"));
    }
}