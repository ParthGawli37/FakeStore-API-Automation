package products;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class DeleteProductTest extends BaseTest {

    @Test
    public void deleteProduct() {

        Response response =
                given()
                .when()
                        .delete(PRODUCT_ENDPOINT + "/1");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().get("id"));
    }
}