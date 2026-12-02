package payloadbuilder;

import commons.TestData;
import java.util.HashMap;
import java.util.Map;

public class StationPayload {

    public static Map<String, Object> createStationPayload() {

        Map<String, Object> payload = new HashMap<>();

        payload.put("external_id", "Pamella_QA_001");
        payload.put("name", TestData.STATION_NAME);
        payload.put("latitude", -29.8587);
        payload.put("longitude", 31.0218);
        payload.put("altitude", 100);

        return payload;
    }

    public static Map<String, Object> updateStationPayload() {

        Map<String, Object> payload = new HashMap<>();

        payload.put("external_id", "Pamella_QA_Updated_001");
        payload.put("name", "Pamella Updated Weather Station");
        payload.put("latitude", -29.8700);
        payload.put("longitude", 31.0300);
        payload.put("altitude", 120);

        return payload;
    }
}