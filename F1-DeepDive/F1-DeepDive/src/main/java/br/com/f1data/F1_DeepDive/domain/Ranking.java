package br.com.f1data.F1_DeepDive.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

import java.math.BigDecimal;

@Entity
@Table(name = "driver_rankings")
public class Ranking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal points;
    private Integer wins;
    @Column(name = "finish_position")
    private Integer position;

    @ManyToOne(optional = false)
    @JoinColumn(name = "driver_id", nullable = false)
    private Driver driver;

    @ManyToOne(optional = false)
    @JoinColumn(name = "constructor_id", nullable = false)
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

    public Long getId() {
        return id;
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
