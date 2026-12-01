package br.com.f1data.F1_DeepDive.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "races")
public class Race {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm");

    private Integer season;
    private String name;
    private Integer number;
    private String locality;
    private String country;
    private LocalDateTime dateTimeRace;
    private LocalDateTime dateTimeFp;
    private LocalDateTime dateTimeSp;
    private LocalDateTime dateTimeTp;
    private LocalDateTime dateTimeQualy;
    @OneToMany(mappedBy = "race", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Result> results = new ArrayList<>();

    protected Race() {
    }

    public Race(Integer season, String name, Integer number, String locality, String country, LocalDateTime dateTimeRace, LocalDateTime dateTimeFp, LocalDateTime dateTimeSp, LocalDateTime dateTimeTp, LocalDateTime dateTimeQualy, List<Result> results) {
        this.season = season;
        this.name = name;
        this.number = number;
        this.locality = locality;
        this.country = country;
        this.dateTimeRace = dateTimeRace;
        this.dateTimeFp = dateTimeFp;
        this.dateTimeSp = dateTimeSp;
        this.dateTimeTp = dateTimeTp;
        this.dateTimeQualy = dateTimeQualy;
        this.results = new ArrayList<>(results);
        this.results.forEach(result -> result.setRace(this));
    }

    public Long getId() {
        return id;
    }

    public Integer getSeason() {
        return season;
    }

    public List<Result> getResults() {
        return results;
    }

    public void setResults(List<Result> results) {
        this.results = new ArrayList<>(results);
        this.results.forEach(result -> result.setRace(this));
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getLocality() {
        return locality;
    }

    public void setLocality(String locality) {
        this.locality = locality;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public LocalDateTime getDateTimeRace() {
        return dateTimeRace;
    }

    public void setDateTimeRace(LocalDateTime dateTimeRace) {
        this.dateTimeRace = dateTimeRace;
    }

    public LocalDateTime getDateTimeFp() {
        return dateTimeFp;
    }

    public void setDateTimeFp(LocalDateTime dateTimeFp) {
        this.dateTimeFp = dateTimeFp;
    }

    public LocalDateTime getDateTimeSp() {
        return dateTimeSp;
    }

    public void setDateTimeSp(LocalDateTime dateTimeSp) {
        this.dateTimeSp = dateTimeSp;
    }

    public LocalDateTime getDateTimeTp() {
        return dateTimeTp;
    }

    public void setDateTimeTp(LocalDateTime dateTimeTp) {
        this.dateTimeTp = dateTimeTp;
    }

    public LocalDateTime getDateTimeQualy() {
        return dateTimeQualy;
    }

    public void setDateTimeQualy(LocalDateTime dateTimeQualy) {
        this.dateTimeQualy = dateTimeQualy;
    }

    private String formatDateTime(LocalDateTime dateTime) {
        return dateTime == null ? "Não informado" : dateTime.format(DATE_TIME_FORMATTER);
    }

    @Override
    public String toString() {
        return
                System.lineSeparator() +
                        number + "º" + System.lineSeparator() +
                        name + " | " +
                        "Localização: " + locality + " | " +
                        "País: " + country + System.lineSeparator() +
                        "Corrida Principal: " + formatDateTime(dateTimeRace) + System.lineSeparator() +
                        "Treino Livre 1: " + formatDateTime(dateTimeFp) + System.lineSeparator() +
                        "Treino Livre 2: " + formatDateTime(dateTimeSp) + System.lineSeparator() +
                        "Treino Livre 3: " + formatDateTime(dateTimeTp) + System.lineSeparator() +
                        "Qualificação: " + formatDateTime(dateTimeQualy) + System.lineSeparator() +
                        System.lineSeparator() + "Resultados:" + System.lineSeparator() +
                        results.stream()
                                .map(result -> "  " + result)
                                .collect(Collectors.joining(System.lineSeparator()));

    }
}
