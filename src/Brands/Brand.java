package Brands;

import java.util.Random;

public class Brand {
    final int PRESTIGEBYDEFAULT=1;
    private String name;
    private  String country;
    private int prestigeScore;

    public Brand(String name,String country,int prestigeScore) {
        this.name = name;
        this.country = country;
        this.comprobacionPrestige(prestigeScore);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getPrestigeScore() {
        return prestigeScore;
    }

    public void setPrestigeScore(int prestigeScore) {
        this.comprobacionPrestige(prestigeScore);
    }

    public void comprobacionPrestige(int prestigeScore) {
        if (prestigeScore > 0 && prestigeScore <= 10) {
            this.prestigeScore = prestigeScore;
        }else  {
            System.out.println("Debe dar un puntaje entre 1 y 10. Por defecto se le asignara el valor de 1");
            this.prestigeScore = PRESTIGEBYDEFAULT;
        }
    }
}
