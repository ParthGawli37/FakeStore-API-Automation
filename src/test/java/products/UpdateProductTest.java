package products;

import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class UpdateProductTest extends BaseTest {

    @Test
    public void updateProduct() {

        String requestBody = "{"
                + "\"title\":\"Gaming Mouse Updated\","
                + "\"price\":1999.99,"
                + "\"description\":\"Updated Mouse\","
                + "\"image\":\"http://example.com/mouse.jpg\","
                + "\"category\":\"electronics\""
                + "}";

        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(requestBody)
                .when()
                        .put(PRODUCT_ENDPOINT + "/1");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().get("id"));
    }
}