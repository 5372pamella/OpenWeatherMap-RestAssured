package requestbuilder;

import commons.BasePath;
import commons.TestData;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BaseRequest {

    public static RequestSpecification getRequest() {

        return given()
                .baseUri(BasePath.BASE_PATH)
                .contentType(ContentType.JSON)
                .queryParam("appid", TestData.API_KEY);
    }
}