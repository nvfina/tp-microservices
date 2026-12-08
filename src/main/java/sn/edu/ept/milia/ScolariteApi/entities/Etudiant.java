package sn.edu.ept.milia.ScolariteApi.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Etudiant {
    @Schema(description = "identifiant de l'etudiant", example = "5" )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;

    private String prenom;

    @Schema(
            description = "numero de telephone ou d'un parent",
            example = "+221 XX XXX XX XX" )
    private String telephone;

    private String adresse;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    private LocalDate dateNaissance;

    private LocalDateTime dateModification;

    private boolean isSenegalais;

    @Column(unique = true)
    private String email;

    private String motDePasse;

    @Override
    public String toString() {
        return "id="+id+" prenom:"+prenom+" senegalais="+isSenegalais+" genre="+genre;
    }

}
