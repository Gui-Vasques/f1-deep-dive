package br.com.f1data.F1_DeepDive.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MRDataDto(
        @JsonAlias("total") Integer total,
        @JsonAlias("limit") Integer limit,
        @JsonAlias("offset") Integer offset,
        @JsonAlias("StandingsTable") StandingsTableDto standingsTable,
        @JsonAlias("RaceTable") RaceTableDto raceTable
) {
}
