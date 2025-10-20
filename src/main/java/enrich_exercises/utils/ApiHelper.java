package enrich_exercises.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class ApiHelper {
    private static final Logger logger = LogManager.getLogger();

    static {
        RestAssured.baseURI = "https://automationexercise.com/api"; // example
    }

    public static Map<String, String> generateTestUserAccount() {
        String randomEmail = "auto_" + System.currentTimeMillis() + "@gmail.com";

        Map<String, String> formData = getStringStringMap(randomEmail);

        logger.info("📩 Creating user via API: {}", randomEmail);

        Response response = given()
                .multiPart("name", formData.get("name"))
                .multiPart("email", formData.get("email"))
                .multiPart("password", formData.get("password"))
                .multiPart("firstname", formData.get("firstname"))
                .multiPart("lastname", formData.get("lastname"))
                .multiPart("address1", formData.get("address1"))
                .multiPart("country", formData.get("country"))
                .multiPart("state", formData.get("state"))
                .multiPart("city", formData.get("city"))
                .multiPart("zipcode", formData.get("zipcode"))
                .multiPart("mobile_number", formData.get("mobile_number"))
                .when()
                .post("/createAccount");


        if (response.getStatusCode() != 200) {
            throw new RuntimeException("❌ Failed to create user: " + response.getStatusLine());
        }

        return Map.of(
                "email", formData.get("email"),
                "password", formData.get("password")
        );
    }

    private static Map<String, String> getStringStringMap(String randomEmail) {
        Map<String, String> formData = new HashMap<>();
        formData.put("name", "Sang Nguyen");
        formData.put("email", randomEmail);
        formData.put("password", "123123");
        formData.put("firstname", "Sang");
        formData.put("lastname", "Nguyen");
        formData.put("address1", "123 abc");
        formData.put("country", "Vietnam");
        formData.put("state", "HCM");
        formData.put("city", "Binh Thanh");
        formData.put("zipcode", "123123");
        formData.put("mobile_number", "0944333333");
        return formData;
    }
}
