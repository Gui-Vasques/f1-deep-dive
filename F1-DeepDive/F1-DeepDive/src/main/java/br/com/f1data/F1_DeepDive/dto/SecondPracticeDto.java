package br.com.f1data.F1_DeepDive.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SecondPracticeDto(
        @JsonAlias("date") String date,
        @JsonAlias("time") String time
) {
}
