package ru.bmstu.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddSatelliteRequest {
    private String constellationName;
    private SatelliteParam satelliteParam;
}