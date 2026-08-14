package br.com.f1data.F1_DeepDive.domain;

public class Constructor {
    private String name;
    private String nationality;

    public Constructor(String name, String nationality){
        this.name = name;
        this.nationality = nationality;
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
        return name + " | " + nationality;
    }
}

