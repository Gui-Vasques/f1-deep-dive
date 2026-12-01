package br.com.f1data.F1_DeepDive.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "drivers")
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String externalId;
    private Integer number;
    private String name;
    private String nationality;

    protected Driver() {
    }

    public Driver(Integer number, String name, String nationality){
        this.number = number;
        this.name = name;
        this.nationality = nationality;
    }

    public Driver(String externalId, Integer number, String name, String nationality) {
        this.externalId = externalId;
        this.number = number;
        this.name = name;
        this.nationality = nationality;
    }

    public static List<Driver> top3Drivers (List<Driver> drivers) {
        return drivers.stream()
                .limit(3)
                .toList();
    }

    public Long getId() {
        return id;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public Integer getNumber() {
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
