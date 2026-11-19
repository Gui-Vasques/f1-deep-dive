package br.com.f1data.F1_DeepDive.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ResultsDto(
        @JsonAlias("number") Integer number,
        @JsonAlias("position") Integer position,
        @JsonAlias("points") BigDecimal points,
        @JsonAlias("Driver") DriverDto driver,
        @JsonAlias("Constructor") ConstructorDto constructor,
        @JsonAlias("grid") Integer grid,
        @JsonAlias("laps") Integer laps,
        @JsonAlias("status") String status,
        @JsonAlias("Time") TimeDto time,
        @JsonAlias("FastestLap") FastestLapDto fastestLap
) {
}
