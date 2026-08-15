package br.com.f1data.F1_DeepDive.domain;

import java.util.ArrayList;
import java.util.List;

public class Championship {
    Integer season;
    List<Ranking> rankings = new ArrayList<>();

    public Championship (Integer season, List<Ranking> rankings) {
        this.season = season;
        this.rankings = rankings;
    }

    public void exibirRanking (){
        System.out.println("Temporada: " + season);
        rankings.forEach(System.out::println);
    }

    public void top3Ranking () {
        var top3 = rankings.stream()
                .limit(3)
                .toList();
        System.out.println("Lista Top 3 Pilotos:");
        System.out.println();
        top3.forEach(System.out::println);
    }
}
