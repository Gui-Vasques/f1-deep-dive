package br.com.f1data.F1_DeepDive.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.math.BigDecimal;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DriverStandingsDto(
        @JsonAlias("points") BigDecimal points,
        @JsonAlias("position") Integer position,
        @JsonAlias("wins") Integer wins,
        @JsonAlias("Driver") DriverDto driver,
        @JsonAlias("Constructors") List<ConstructorDto> constructor) {
}
