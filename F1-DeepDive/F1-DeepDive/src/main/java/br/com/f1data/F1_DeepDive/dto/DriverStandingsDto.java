package br.com.f1data.F1_DeepDive.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DriverStandingsDto(
        @JsonAlias("points") Integer points,
        @JsonAlias("wins") Integer wins,
        @JsonAlias("Driver") DriverDto driver) {
}
