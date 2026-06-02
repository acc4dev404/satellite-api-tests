package ru.bmstu.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum SatelliteType {
    @JsonProperty("COMMUNICATION")
    COMMUNICATION,

    @JsonProperty("IMAGING")
    IMAGING
}