package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class TestDataProvider {
    private static JsonNode testData;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            testData = mapper.readTree(new File("src/test/resources/testdata.json"));
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load test data");
        }
    }

    public static String getFromCity() {
        return testData.get("cities").get("from").asText();
    }

    public static String getToCity() {
        return testData.get("cities").get("to").asText();
    }

    public static String getToFullName() {
        return testData.get("cities").get("toFullName").asText();
    }

    public static String getCurrency() {
        return testData.get("currency").asText();
    }

    public static int getAdultCount() {
        return testData.get("passengers").get("adults").asInt();
    }

    public static String[] getRadioButtons() {
        JsonNode radioButtons = testData.get("radioButtons");
        String[] buttons = new String[radioButtons.size()];
        for (int i = 0; i < radioButtons.size(); i++) {
            buttons[i] = radioButtons.get(i).asText();
        }
        return buttons;
    }

    public static int getExpectedRadioButtonCount() {
        return testData.get("expectedRadioButtonCount").asInt();
    }
}