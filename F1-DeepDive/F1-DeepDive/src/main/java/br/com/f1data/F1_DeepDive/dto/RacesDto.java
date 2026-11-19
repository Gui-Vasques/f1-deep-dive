package br.com.f1data.F1_DeepDive.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RacesDto(
        @JsonAlias("season") Integer season,
        @JsonAlias("round") Integer round,
        @JsonAlias("raceName") String raceName,
        @JsonAlias("date") String date,
        @JsonAlias("time") String time,
        @JsonAlias("Circuit") CircuitDto circuit,
        @JsonAlias("FirstPractice") FirstPracticeDto firstPractice,
        @JsonAlias("SecondPractice") SecondPracticeDto secondPractice,
        @JsonAlias("ThirdPractice") ThirdPracticeDto thirdPractice,
        @JsonAlias("Qualifying") QualifyingDto qualifying,
        @JsonAlias("Results") List<ResultsDto> results
) {
}
