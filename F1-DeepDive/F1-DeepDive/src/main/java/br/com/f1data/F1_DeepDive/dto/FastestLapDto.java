package br.com.f1data.F1_DeepDive.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FastestLapDto(
        @JsonAlias("rank") Integer rank,
        @JsonAlias("lap") Integer lap,
        @JsonAlias("Time") TimeDto time
) {
}
