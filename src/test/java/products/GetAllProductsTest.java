package products;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class GetAllProductsTest extends BaseTest {

    @Test
    public void getAllProducts() {

        Response response =
                given()
                .when()
                .get("/products");

        System.out.println(response.asPrettyString());

        Assert.assertEquals(
                response.getStatusCode(),
                200);

        Assert.assertTrue(
                response.getTime() < 5000);
    }
}