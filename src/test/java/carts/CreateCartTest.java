package carts;

import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class CreateCartTest extends BaseTest {

    @Test
    public void createCart() {

        String requestBody = "{"
                + "\"userId\":38,"
                + "\"products\":[{"
                + "\"productId\":1,"
                + "\"quantity\":2"
                + "}]"
                + "}";

        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                .when()
                        .post(CART_ENDPOINT);

        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertNotNull(response.jsonPath().get("id"));
    }
}