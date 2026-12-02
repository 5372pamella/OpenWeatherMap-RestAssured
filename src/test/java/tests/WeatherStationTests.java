package tests;

import commons.BasePath;
import payloadbuilder.StationPayload;
import requestbuilder.BaseRequest;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;

public class WeatherStationTests {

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

    @Test
    public void getAllWeatherStations() {

        BaseRequest.getRequest()
                .when()
                .get(BasePath.STATIONS_ENDPOINT)
                .then()
                .log().body()
                .statusCode(200)
                .body("name", hasItem("Pamella RestAssured QA Station"));
    }

    @Test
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
                .body("name", equalTo("Pamella RestAssured QA Station"));
    }

    @Test(dependsOnMethods = "createWeatherStation")
    public void deleteWeatherStation() {

        String requestPath = BasePath.STATIONS_ENDPOINT + "/" + stationId;

        BaseRequest.getRequest()
                .when()
                .delete(requestPath)
                .then()
                .statusCode(204);
        BaseRequest.getRequest()
                .when()
                .get(requestPath)
                .then()
                .statusCode(404);
    }
}