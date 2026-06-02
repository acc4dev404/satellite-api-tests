package ru.bmstu.tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.bmstu.dto.*;

import java.util.List;

import static org.hamcrest.Matchers.*;

@Feature("Constellation API")
@Epic("Satellite System API")
public class ConstellationTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("[200] POST /api/constellations - Создание группировки со спутниками")
    @Description("Создаёт новую группировку с двумя спутниками")
    @Step("Создание группировки с именем {constellationName}")
    void createConstellation() {
        String constellationName = generateUniqueName("TestConstellation");
        Allure.addAttachment("Constellation Name", constellationName);

        List<SatelliteParam> satellites = List.of(
                new CommunicationSatelliteParam("TestComm", 0.85, 500.0),
                new ImagingSatelliteParam("TestImaging", 0.75, 2.5)
        );

        Allure.addAttachment("Satellites Count", "text/plain", String.valueOf(satellites.size()));
        Allure.addAttachment("Satellite 1", "TestComm (COMMUNICATION)");
        Allure.addAttachment("Satellite 2", "TestImaging (IMAGING)");

        var request = new CreateConstellationRequest(constellationName, satellites);

        post("/constellations", request)
                .then()
                .statusCode(200)
                .body("constellationName", equalTo(constellationName))
                .body("message", containsString("успешно создана"));

        Allure.addAttachment("Test Result", "text/plain", "Группировка " + constellationName + " успешно создана");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("[200] GET /api/constellations/status - Получение статуса всех группировок")
    @Description("Получает статус всех существующих группировок")
    @Step("Получение статуса всех группировок")
    void getAllConstellationsStatus() {
        Allure.addAttachment("Expected", "text/plain", "Статус код 200");

        get("/constellations/status")
                .then()
                .statusCode(200);

        Allure.addAttachment("Test Result", "text/plain", "Статус всех группировок успешно получен");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("[200] GET /api/constellations/{name}/status - Получение статуса конкретной группировки")
    @Description("Получает статус группировки по имени")
    @Step("Получение статуса группировки {constellationName}")
    void getConstellationStatus() {
        String constellationName = generateUniqueName("StatusTest");
        Allure.addAttachment("Constellation Name", constellationName);

        // Создаём группировку
        List<SatelliteParam> emptySatellites = List.of();
        var createRequest = new CreateConstellationRequest(constellationName, emptySatellites);
        post("/constellations", createRequest).then().statusCode(200);
        Allure.addAttachment("Step 1", "Группировка создана");

        // Получаем статус
        get("/constellations/{name}/status", constellationName)
                .then()
                .statusCode(200)
                .body("constellationName", equalTo(constellationName))
                .body("satelliteCount", equalTo(0));

        Allure.addAttachment("Test Result", "text/plain", "Статус группировки " + constellationName + " получен");
    }
}