package ru.bmstu.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ImagingSatelliteParam extends SatelliteParam {
    private Double resolution;

    public ImagingSatelliteParam(String name, Double batteryLevel, Double resolution) {
        super(SatelliteType.IMAGING, name, batteryLevel);
        this.resolution = resolution;
    }
}