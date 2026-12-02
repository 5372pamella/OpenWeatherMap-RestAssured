package tests;

import commons.BasePath;
import requestbuilder.BaseRequest;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import java.util.Map;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class WeatherStationNegativeTests {

    @Test
    public void getDeletedStation() {

        String nonExistingId = "000000000000000000000000";

        BaseRequest.getRequest()
                .when()
                .get(BasePath.STATIONS_ENDPOINT + "/" + nonExistingId)
                .then()
                .statusCode(404)
                .body("message", equalTo("Station not found"));
    }

    @Test
    public void createStationWithoutName() {

        Map<String, Object> payload = Map.of(
                "external_id", "Pamella_QA_003",
                "latitude", -29.8587,
                "longitude", 31.0218,
                "altitude", 100
        );

        BaseRequest.getRequest()
                .body(payload)
                .when()
                .post(BasePath.STATIONS_ENDPOINT)
                .then()
                .statusCode(400)
                .body("code", equalTo(400001))
                .body("message", equalTo("Bad or zero length station name"));
    }

    @Test
    public void createStationWithEmptyName() {

        Map<String, Object> payload = Map.of(
                "external_id", "Pamella_QA_004",
                "name", "",
                "latitude", -29.8587,
                "longitude", 31.0218,
                "altitude", 100
        );

        BaseRequest.getRequest()
                .body(payload)
                .when()
                .post(BasePath.STATIONS_ENDPOINT)
                .then()
                .statusCode(400)
                .body("code", equalTo(400001))
                .body("message", equalTo("Bad or zero length station name"));
    }

    @Test
    public void createStationWithInvalidLatitude() {

        Map<String, Object> payload = Map.of(
                "external_id", "Pamella_QA_005",
                "name", "Pamella QA Invalid Latitude",
                "latitude", 95,
                "longitude", 31.0218,
                "altitude", 100
        );

        BaseRequest.getRequest()
                .body(payload)
                .when()
                .post(BasePath.STATIONS_ENDPOINT)
                .then()
                .statusCode(400)
                .body("code", equalTo(400001))
                .body("message", equalTo("Station latitude should be in (-90:90)"));
    }

    @Test
    public void createStationWithInvalidLongitude() {

        Map<String, Object> payload = Map.of(
                "external_id", "Pamella_QA_006",
                "name", "Pamella QA Invalid Longitude",
                "latitude", -29.8587,
                "longitude", 200,
                "altitude", 100
        );

        BaseRequest.getRequest()
                .body(payload)
                .when()
                .post(BasePath.STATIONS_ENDPOINT)
                .then()
                .statusCode(400)
                .body("code", equalTo(400001))
                .body("message", equalTo("Station longitude should be in (-180:180)"));
    }

    @Test
    public void getStationsWithInvalidApiKey() {

        given()
                .baseUri(BasePath.BASE_PATH)
                .queryParam("appid", "invalid_api_key_123")
                .when()
                .get(BasePath.STATIONS_ENDPOINT)
                .then()
                .statusCode(401)
                .body("cod", equalTo(401))
                .body("message", org.hamcrest.Matchers.containsString("Invalid API key"));
    }

    @Test
    public void getStationWithInvalidId() {

        String invalidId = "invalid_station_id_123";

        BaseRequest.getRequest()
                .when()
                .get(BasePath.STATIONS_ENDPOINT + "/" + invalidId)
                .then()
                .statusCode(400)
                .body("code", equalTo(400002))
                .body("message", equalTo("Station id not valid"));
    }
}
