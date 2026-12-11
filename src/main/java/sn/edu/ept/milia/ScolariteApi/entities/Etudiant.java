package sn.edu.ept.milia.ScolariteApi.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

@Getter
@Setter
@Entity

//@Table(name = "APPRENANT")
public class Etudiant {
    @Schema(description = "identifiant de l'etudiant", example = "5" )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JsonIgnore
    @OneToOne(mappedBy = "etudiant", fetch = FetchType.EAGER)
    private Carte carte;

    private String nom;

    private String prenom;

    @Schema(
            description = "numero de telephone ou d'un parent",
            example = "+221 XX XXX XX XX" )

    @Column(unique = true)
    private String telephone;

    private String adresse;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    private LocalDate dateNaissance;

    private LocalDateTime dateModification;

    private LocalDateTime dateCreation;

    private boolean isSenegalais;

    @Column(unique = true)
    private String email;

    @Column(nullable = false)
    private String motDePasse = "1234";

    @Transient //la colonne ne sear pas cree dans la BD
    private Integer age;

    @Override
    public String toString() {
        return "id="+id+" prenom:"+prenom+" senegalais="+isSenegalais+" genre="+genre;
    }

    @PrePersist //avant d'inserrer dans la BD
    public void onCreate(){
        dateCreation=LocalDateTime.now();
        dateModification=dateCreation;

    }

    @PreUpdate
    public void onUpdate(){
        dateModification = LocalDateTime.now();
    }

    @PostLoad
    public void calculAge(){
        if (dateNaissance != null){
            age = Period.between(dateNaissance, LocalDate.now()).getYears();
        }
    }

}
