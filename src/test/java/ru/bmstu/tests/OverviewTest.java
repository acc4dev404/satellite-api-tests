package ru.bmstu.tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

@Feature("Overview API")
@Epic("Satellite System API")
public class OverviewTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("[200] GET /api/overview - Получение сводки по системе")
    @Description("Получает агрегированную статистику по всем группировкам и спутникам")
    @Step("Получение сводки по системе")
    void getOverview() {
        String[] expectedFields = {
                "totalConstellations", "totalSatellites", "activeSatellites",
                "inactiveSatellites", "criticalBatterySatellites", "constellations"
        };

        Allure.addAttachment("Expected Fields", "text/plain", String.join(", ", expectedFields));

        get("/overview")
                .then()
                .statusCode(200)
                .body("$", hasKey("totalConstellations"))
                .body("$", hasKey("totalSatellites"))
                .body("$", hasKey("activeSatellites"))
                .body("$", hasKey("inactiveSatellites"))
                .body("$", hasKey("criticalBatterySatellites"))
                .body("$", hasKey("constellations"));

        Allure.addAttachment("Test Result", "text/plain", "Сводка по системе успешно получена");
    }
}