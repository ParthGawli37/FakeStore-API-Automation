package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    protected static final String PRODUCT_ENDPOINT =
            "/products";

    protected static final String CART_ENDPOINT =
            "/carts";

    protected static final String USER_ENDPOINT =
            "/users";

    @BeforeClass
    public void setup() {

        RestAssured.baseURI =
                "https://fakestoreapi.com";
    }
}