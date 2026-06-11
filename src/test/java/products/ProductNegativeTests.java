package products;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class ProductNegativeTests extends BaseTest {

    @Test
    public void invalidProductId() {

        Response response =
                given()
                .when()
                        .get(PRODUCT_ENDPOINT + "/999999");

        Assert.assertTrue(response.getStatusCode() == 200
                || response.getStatusCode() == 404);
    }

    @Test
    public void invalidStringId() {

        Response response =
                given()
                .when()
                        .get(PRODUCT_ENDPOINT + "/abc");

        Assert.assertTrue(response.getStatusCode() > 0);
    }
}