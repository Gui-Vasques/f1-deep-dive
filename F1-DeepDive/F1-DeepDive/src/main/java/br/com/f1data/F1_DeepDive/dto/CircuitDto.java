package br.com.f1data.F1_DeepDive.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CircuitDto(
        @JsonAlias("circuitId") String id,
        @JsonAlias("circuitName") String circuitName,
        @JsonAlias("Location") LocationDto location
) {
}
