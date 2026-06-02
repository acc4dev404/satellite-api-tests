package ru.bmstu.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MissionRequest {
    private List<String> constellationNames;
    private boolean activateBeforeMission;
    private boolean showStatusAfterMission;
}