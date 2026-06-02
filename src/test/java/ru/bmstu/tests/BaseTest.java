package ru.bmstu.tests;

import io.qameta.allure.Allure;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;

import java.util.UUID;

public abstract class BaseTest {

    protected static String BASE_URL;
    protected static String API_PATH;

    @BeforeAll
    public static void setUp() {
        BASE_URL = ConfigReader.getBaseUrl();
        API_PATH = ConfigReader.getApiPath();

        RestAssured.baseURI = BASE_URL;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

        Allure.parameter("Base URL", BASE_URL);
        Allure.parameter("API Path", API_PATH);
    }

    protected String generateUniqueName(String prefix) {
        String name = prefix + "_" + UUID.randomUUID().toString().substring(0, 8);
        Allure.parameter("Generated name", name);
        return name;
    }

    protected void logRequest(String method, String endpoint, Object body) {
        Allure.addAttachment("Request Method", "text/plain", method);
        Allure.addAttachment("Request Endpoint", "text/plain", endpoint);
        if (body != null) {
            Allure.addAttachment("Request Body", "application/json", body.toString());
        }
    }

    protected void logResponse(Response response) {
        Allure.addAttachment("Response Status", "text/plain", String.valueOf(response.statusCode()));
        Allure.addAttachment("Response Body", "application/json", response.asString());
    }

    protected Response post(String endpoint, Object body) {
        logRequest("POST", endpoint, body);
        Response response = RestAssured.given()
                .basePath(API_PATH)
                .contentType(ContentType.JSON)
                .body(body)
                .post(endpoint);
        logResponse(response);
        return response;
    }

    protected Response get(String endpoint, Object... pathParams) {
        logRequest("GET", endpoint, null);
        Response response = RestAssured.given()
                .basePath(API_PATH)
                .get(endpoint, pathParams);
        logResponse(response);
        return response;
    }

    protected Response delete(String endpoint, Object... pathParams) {
        logRequest("DELETE", endpoint, null);
        Response response = RestAssured.given()
                .basePath(API_PATH)
                .delete(endpoint, pathParams);
        logResponse(response);
        return response;
    }
}