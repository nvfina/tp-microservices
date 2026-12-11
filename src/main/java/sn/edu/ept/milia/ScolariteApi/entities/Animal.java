package sn.edu.ept.milia.ScolariteApi.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Animal {
    private String nom;

    public Animal(String nom){
        this.nom = nom;
    }

    @Override
    public String toString(){
        return "Animal nom ="+ nom;
    }
}
