import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostmanEchoTest {

    @Test
    public void testGet() {
        given()
                .baseUri("https://postman-echo.com")
                .when()
                .get("/get?foo1=bar1&foo2=bar2")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("url", equalTo("https://postman-echo.com/get?foo1=bar1&foo2=bar2"));
    }

    @Test
    public void testPostRawText() {
        given()
                .baseUri("https://postman-echo.com")
                .contentType("application/json")
                .body("{\"key\": \"value\"}")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("json.key", equalTo("value"));
    }

    @Test
    public void testPostFormData() {
        given()
                .baseUri("https://postman-echo.com")
                .multiPart("foo1", "bar1")
                .multiPart("foo2", "bar2")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("form.foo1", equalTo("bar1"))
                .body("form.foo2", equalTo("bar2"));
    }

    @Test
    public void testPut() {
        given()
                .baseUri("https://postman-echo.com")
                .contentType("application/json")
                .body("{\"key\": \"value\"}")
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .body("json.key", equalTo("value"));
    }

    @Test
    public void testPatch() {
        given()
                .baseUri("https://postman-echo.com")
                .contentType("application/json")
                .body("{\"key\": \"value\"}")
                .when()
                .patch("/patch")
                .then()
                .statusCode(200)
                .body("json.key", equalTo("value"));
    }

    @Test
    public void testDelete() {
        given()
                .baseUri("https://postman-echo.com")
                .when()
                .delete("/delete")
                .then()
                .statusCode(200);
    }
}