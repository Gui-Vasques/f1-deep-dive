package br.com.f1data.F1_DeepDive.domain;

import java.math.BigDecimal;

public class Result {
    private BigDecimal points;
    private Integer position;
    private Driver driver;
    private Constructor constructor;

    public Result (BigDecimal points, Integer position, Driver driver, Constructor constructor) {
        this.points = points;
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
        return "Posição: " + position
                + " | Piloto: " + driver.getName()
                + " | Pontos: " + points
                + " | Construtor: " + constructor.getName();
    }
}
