package ru.bmstu.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SingleSatelliteMissionRequest {
    private String constellationName;
    private String satelliteName;
    private boolean activateBeforeMission;
}