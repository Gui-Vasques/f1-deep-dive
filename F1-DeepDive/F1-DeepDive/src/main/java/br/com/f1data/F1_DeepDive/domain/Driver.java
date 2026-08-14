package br.com.f1data.F1_DeepDive.domain;

import java.util.List;
import java.util.stream.Collectors;

public class Driver {
    private Integer number;
    private String name;
    private String nationality;

    public Driver(Integer number, String name, String nationality){
        this.number = number;
        this.name = name;
        this.nationality = nationality;
    }

    public static List<Driver> top3Drivers (List<Driver> drivers) {
        return drivers.stream()
                .limit(3)
                .toList();
    }

    public Integer getnumber() {
        return number;
    }

    public void setNumero(Integer number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    @Override
    public String toString() {
        return name + " | " + number + " | " + nationality;
    }
}
