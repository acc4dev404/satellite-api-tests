package ru.bmstu.tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@Feature("Health Check")
@Epic("Satellite System API")
public class HealthCheckTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("[200] GET /actuator/health - Проверка доступности сервера")
    @Description("Проверяет, что сервер доступен и возвращает статус UP")
    @Step("Выполнение health check запроса")
    void healthCheck() {
        Allure.addAttachment("Endpoint", "text/plain", "/actuator/health");
        Allure.addAttachment("Expected Status", "text/plain", "200 OK");
        Allure.addAttachment("Expected Body Field", "text/plain", "status = UP");

        given()
                .when()
                .get("/actuator/health")
                .then()
                .statusCode(200)
                .body("status", equalTo("UP"));

        Allure.addAttachment("Test Result", "text/plain", "Сервер доступен, статус UP");
    }
}