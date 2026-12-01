package br.com.f1data.F1_DeepDive.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "championships")
public class Championship {
    @Id
    private Integer season;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "championship_season")
    private List<Ranking> rankings = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "championship_season")
    private List<Race> races = new ArrayList<>();

    protected Championship() {
    }

    public Championship (Integer season, List<Ranking> rankings, List<Race> races) {
        this.season = season;
        this.rankings = new ArrayList<>(rankings);
        this.races = new ArrayList<>(races);
    }

    public void exibirRanking() {
        System.out.println("Temporada: " + season);
        rankings.forEach(System.out::println);
        races.forEach(System.out::println);
    }

    public List<Ranking> top3Ranking () {
        return rankings.stream()
                .limit(3)
                .toList();
    }

    public List<Ranking> exibirPiloto(String nome) {
        return rankings.stream()
                        .filter(r -> r.getDriver().getName().toLowerCase().contains(nome.toLowerCase()))
                        .toList();
    }

    public List<Ranking> compararPilotos(String nome1, String nome2) {
        return rankings.stream()
                .filter(r -> r.getDriver().getName().toLowerCase().contains(nome1.toLowerCase())
                        || r.getDriver().getName().toLowerCase().contains(nome2.toLowerCase()))
                .toList();
    }

    public Integer getSeason() {
        return season;
    }

    public void setSeason(Integer season) {
        this.season = season;
    }

    public List<Ranking> getRankings() {
        return rankings;
    }

    public void setRankings(List<Ranking> rankings) {
        this.rankings = new ArrayList<>(rankings);
    }

    public List<Race> getRaces() {
        return races;
    }

    public void setRaces(List<Race> races) {
        this.races = new ArrayList<>(races);
    }
}
