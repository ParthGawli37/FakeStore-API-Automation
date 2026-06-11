package products;

import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class CreateProductTest extends BaseTest {

    @Test
    public void createProduct() {

        String requestBody = "{"
                + "\"title\":\"Gaming Mouse\","
                + "\"price\":1499.99,"
                + "\"description\":\"Wireless Gaming Mouse\","
                + "\"image\":\"http://example.com/mouse.jpg\","
                + "\"category\":\"electronics\""
                + "}";

        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                .when()
                        .post(PRODUCT_ENDPOINT);

        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertNotNull(response.jsonPath().get("id"));
        Assert.assertEquals(response.jsonPath().getString("title"), "Gaming Mouse");
    }
}