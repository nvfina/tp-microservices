package sn.edu.ept.milia.ScolariteApi.dto;


import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;

public record EtudiantSimple(Integer id, String nom, String prenom, String numCarte) {  //un record c'est une classe qu'on ne peut modiifer

    public static EtudiantSimple from (Etudiant e){
       return new EtudiantSimple(
                e.getId(),
                e.getNom(),
                e.getPrenom(),
                e.getCarte() == null?null: e.getCarte().getNumero()
        );

    }



}
