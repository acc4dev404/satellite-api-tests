package ru.bmstu.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateConstellationRequest {
    private String constellationName;
    private List<SatelliteParam> satelliteParams;
}