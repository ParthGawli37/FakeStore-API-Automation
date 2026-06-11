package products;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GetSingleProductTest extends BaseTest {

    @Test
    public void getSingleProduct() {

        Response response =
                given()
                .when()
                .get("/products/1");

        Assert.assertEquals(
                response.getStatusCode(),
                200);

        Assert.assertNotNull(
                response.jsonPath().get("id"));

        Assert.assertNotNull(
                response.jsonPath().get("title"));

        Assert.assertNotNull(
                response.jsonPath().get("price"));

        Assert.assertNotNull(
                response.jsonPath().get("category"));

        Assert.assertTrue(
                response.getTime() < 5000);
    }
}