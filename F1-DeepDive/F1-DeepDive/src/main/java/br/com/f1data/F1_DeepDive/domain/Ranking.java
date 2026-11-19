package br.com.f1data.F1_DeepDive.domain;

import java.math.BigDecimal;

public class Ranking {
    private BigDecimal points;
    private Integer wins;
    private Integer position;
    private Driver driver;
    private Constructor constructor;

    public Ranking() {

    }

    public Ranking(BigDecimal points, Integer wins, Integer position, Driver driver, Constructor constructor){
        this.points = points;
        this.wins = wins;
        this.position = position;
        this.driver = driver;
        this.constructor = constructor;
    }

    public BigDecimal getPoints() {
        return points;
    }

    public void setPoints(BigDecimal points) {
        this.points = points;
    }

    public Integer getWins() {
        return wins;
    }

    public void setWins(Integer wins) {
        this.wins = wins;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Constructor getConstructor() {
        return constructor;
    }

    public void setConstructor(Constructor constructor) {
        this.constructor = constructor;
    }

    @Override
    public String toString() {
        return position + "º " + driver.getName() + " | " + wins + " vitorias | " + points + " pontos | " + "Equipe: " + constructor.getName();
    }
}
