package ru.bmstu.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class CommunicationSatelliteParam extends SatelliteParam {
    private Double bandwidth;

    public CommunicationSatelliteParam(String name, Double batteryLevel, Double bandwidth) {
        super(SatelliteType.COMMUNICATION, name, batteryLevel);
        this.bandwidth = bandwidth;
    }
}