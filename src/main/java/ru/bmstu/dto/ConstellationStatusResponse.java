package ru.bmstu.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConstellationStatusResponse {
    private String constellationName;
    private int satelliteCount;
    private Map<String, String> satelliteStatuses;
    private Map<String, Double> batteryLevels;
}