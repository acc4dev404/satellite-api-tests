package ru.bmstu.tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.bmstu.dto.*;

import java.util.List;

import static org.hamcrest.Matchers.*;

@Feature("Mission API")
@Epic("Satellite System API")
public class MissionTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("[200] POST /api/missions - Выполнение миссии для группировки")
    @Description("Выполняет миссию для указанной группировки")
    @Step("Выполнение миссии для группировки {constellationName}")
    void executeMission() {
        String constellationName = generateUniqueName("MissionTest");
        Allure.addAttachment("Constellation Name", constellationName);

        // Создаём группировку со спутником
        List<SatelliteParam> satellites = List.of(
                new CommunicationSatelliteParam("CommSat", 0.9, 500.0)
        );

        var createRequest = new CreateConstellationRequest(constellationName, satellites);
        post("/constellations", createRequest).then().statusCode(200);
        Allure.addAttachment("Step 1", "Группировка со спутником создана");

        // Выполняем миссию
        var request = new MissionRequest(
                List.of(constellationName),
                true,
                true
        );

        post("/missions", request)
                .then()
                .statusCode(200);

        Allure.addAttachment("Test Result", "text/plain", "Миссия для группировки " + constellationName + " выполнена");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("[200] POST /api/missions/satellite - Выполнение миссии для спутника")
    @Description("Выполняет миссию для конкретного спутника")
    @Step("Выполнение миссии для спутника {satelliteName}")
    void executeSatelliteMission() {
        String constellationName = generateUniqueName("SatelliteMissionTest");
        String satelliteName = "TargetSat";

        Allure.addAttachment("Constellation Name", constellationName);
        Allure.addAttachment("Satellite Name", satelliteName);

        // Создаём группировку со спутником
        List<SatelliteParam> satellites = List.of(
                new CommunicationSatelliteParam(satelliteName, 0.9, 500.0)
        );

        var createRequest = new CreateConstellationRequest(constellationName, satellites);
        post("/constellations", createRequest).then().statusCode(200);
        Allure.addAttachment("Step 1", "Группировка со спутником создана");

        // Выполняем миссию для спутника
        var request = new SingleSatelliteMissionRequest(
                constellationName,
                satelliteName,
                true
        );

        post("/missions/satellite", request)
                .then()
                .statusCode(200);

        Allure.addAttachment("Test Result", "text/plain", "Миссия для спутника " + satelliteName + " выполнена");
    }

    @Test
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("[200] POST /api/missions/full-cycle - Полный цикл миссии")
    @Description("Создаёт группировку, активирует спутники, выполняет миссию и возвращает статус")
    @Step("Полный цикл миссии для группировки {constellationName}")
    void fullMissionCycle() {
        String constellationName = generateUniqueName("FullCycleTest");
        Allure.addAttachment("Constellation Name", constellationName);

        List<SatelliteParam> satellites = List.of(
                new CommunicationSatelliteParam("CycleComm", 0.95, 1000.0),
                new ImagingSatelliteParam("CycleImaging", 0.85, 1.2)
        );

        Allure.addAttachment("Satellites", "2 спутника: CycleComm (COMMUNICATION), CycleImaging (IMAGING)");

        var request = new CreateConstellationRequest(constellationName, satellites);

        post("/missions/full-cycle", request)
                .then()
                .statusCode(200)
                .body("constellationName", equalTo(constellationName))
                .body("satelliteCount", equalTo(2))
                .body("satelliteStatuses", hasKey("CycleComm"))
                .body("satelliteStatuses", hasKey("CycleImaging"));

        Allure.addAttachment("Test Result", "text/plain", "Полный цикл миссии для группировки " + constellationName + " выполнен");
    }
}