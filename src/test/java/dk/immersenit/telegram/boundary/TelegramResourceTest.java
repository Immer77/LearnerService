package dk.immersenit.telegram.boundary;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

@QuarkusTest
class TelegramResourceTest {

    @Test
    @Disabled
    void sendUpdates() {
        given().body("{\"message\": \"Hello Comrade\"}").then().statusCode(200);
    }
}