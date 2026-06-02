package ru.bmstu.tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.bmstu.dto.*;

import java.util.List;

import static org.hamcrest.Matchers.*;

@Feature("Satellite API")
@Epic("Satellite System API")
public class SatelliteTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("[200] POST /api/constellations/satellites - Добавление спутника в группировку")
    @Description("Добавляет новый спутник в существующую группировку")
    @Step("Добавление спутника в группировку {constellationName}")
    void addSatellite() {
        String constellationName = generateUniqueName("AddSatelliteTest");
        String satelliteName = "NewSatellite";

        Allure.addAttachment("Constellation Name", constellationName);
        Allure.addAttachment("Satellite Name", satelliteName);

        // Создаём группировку
        List<SatelliteParam> emptySatellites = List.of();
        var createRequest = new CreateConstellationRequest(constellationName, emptySatellites);
        post("/constellations", createRequest).then().statusCode(200);
        Allure.addAttachment("Step 1", "Группировка создана");

        // Добавляем спутник
        var request = new AddSatelliteRequest(
                constellationName,
                new ImagingSatelliteParam(satelliteName, 0.9, 1.5)
        );

        post("/constellations/satellites", request)
                .then()
                .statusCode(200)
                .body("message", containsString("успешно добавлен"));

        Allure.addAttachment("Test Result", "text/plain", "Спутник " + satelliteName + " успешно добавлен");
    }

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("[200] DELETE /api/constellations/{constellationName}/satellites/{satelliteName} - Удаление спутника")
    @Description("Удаляет спутник из группировки")
    @Step("Удаление спутника {satelliteName} из группировки {constellationName}")
    void removeSatellite() {
        String constellationName = generateUniqueName("DeleteTest");
        String satelliteName = "SatelliteToDelete";

        Allure.addAttachment("Constellation Name", constellationName);
        Allure.addAttachment("Satellite Name", satelliteName);

        // Создаём группировку со спутником
        List<SatelliteParam> satellites = List.of(
                new ImagingSatelliteParam(satelliteName, 0.8, 2.0)
        );

        var createRequest = new CreateConstellationRequest(constellationName, satellites);
        post("/constellations", createRequest).then().statusCode(200);
        Allure.addAttachment("Step 1", "Группировка со спутником создана");

        // Удаляем спутник
        delete("/constellations/{constellationName}/satellites/{satelliteName}",
                constellationName, satelliteName)
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("message", containsString("успешно удален"));

        Allure.addAttachment("Test Result", "text/plain", "Спутник " + satelliteName + " успешно удалён");
    }
}