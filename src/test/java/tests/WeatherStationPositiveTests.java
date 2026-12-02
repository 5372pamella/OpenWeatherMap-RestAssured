package tests;

import commons.BasePath;
import payloadbuilder.StationPayload;
import requestbuilder.BaseRequest;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

public class WeatherStationPositiveTests {

    private String stationId;

    @Test
    public void createWeatherStation() {

        stationId = BaseRequest.getRequest()
                .body(StationPayload.createStationPayload())
                .when()
                .post(BasePath.STATIONS_ENDPOINT)
                .then()
                .statusCode(201)
                .body("name", equalTo("Pamella RestAssured QA Station"))
                .extract()
                .path("ID");

        System.out.println("Created Station ID: " + stationId);
    }

    @Test(dependsOnMethods = {"createWeatherStation", "getWeatherStationById"})
    public void updateWeatherStation() {

        String requestPath = BasePath.STATIONS_ENDPOINT + "/" + stationId;

        BaseRequest.getRequest()
                .body(StationPayload.updateStationPayload())
                .when()
                .put(requestPath)
                .then()
                .statusCode(200)
                .body("name", equalTo("Pamella Updated Weather Station"))
                .body("external_id", equalTo("Pamella_QA_Updated_001"))
                .body("altitude", equalTo(120));
    }

    @Test(dependsOnMethods = "updateWeatherStation")
    public void verifyUpdatedWeatherStation() {

        String requestPath = BasePath.STATIONS_ENDPOINT + "/" + stationId;

        BaseRequest.getRequest()
                .when()
                .get(requestPath)
                .then()
                .statusCode(200)
                .body("name", equalTo("Pamella Updated Weather Station"))
                .body("external_id", equalTo("Pamella_QA_Updated_001"));
    }

    @Test(dependsOnMethods = "updateWeatherStation")
    public void getAllWeatherStations() {

        BaseRequest.getRequest()
                .when()
                .get(BasePath.STATIONS_ENDPOINT)
                .then()
                .statusCode(200)
                .body("$", instanceOf(java.util.List.class))
                .body("$", not(empty()))
                .body("name", hasItem("Pamella Updated Weather Station"));
    }

    @Test(dependsOnMethods = "createWeatherStation")
    public void getWeatherStationById() {

        String requestPath = BasePath.STATIONS_ENDPOINT + "/" + stationId;

        System.out.println("HTTP Method: GET");
        System.out.println("Request Path: " + requestPath);

        BaseRequest.getRequest()
                .when()
                .get(requestPath)
                .then()
                .log().body()
                .statusCode(200)
                .body("id", equalTo(stationId))
                .body("external_id", equalTo("Pamella_QA_001"))
                .body("name", equalTo("Pamella RestAssured QA Station"));
    }

    @Test(dependsOnMethods = {"updateWeatherStation", "getAllWeatherStations", "getWeatherStationById"})
    public void deleteWeatherStation() {

        String requestPath = BasePath.STATIONS_ENDPOINT + "/" + stationId;

        BaseRequest.getRequest()
                .when()
                .delete(requestPath)
                .then()
                .statusCode(204);

    }

    @Test(dependsOnMethods = "deleteWeatherStation")
    public void verifyStationDeleted() {

        String requestPath = BasePath.STATIONS_ENDPOINT + "/" + stationId;

        BaseRequest.getRequest()
                .when()
                .get(requestPath)
                .then()
                .statusCode(404);
    }
}
