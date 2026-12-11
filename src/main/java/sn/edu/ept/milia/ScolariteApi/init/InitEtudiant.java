
package sn.edu.ept.milia.ScolariteApi.init;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import sn.edu.ept.milia.ScolariteApi.entities.Carte;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.entities.Genre;
import sn.edu.ept.milia.ScolariteApi.repositories.CarteRepository;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Locale;

@Slf4j
@Profile({"dev", "test"})
@Order(4)
@RequiredArgsConstructor
@Component
public class InitEtudiant implements CommandLineRunner {

    @Value("${tests.nbEtudiant}")
    private Integer nbEtudiantToCreate;

    @Value("${tests.tauxHomme}")
    private Double tauxHomme;

    @Value("${tests.tauxSn}")
    private Double tauxSn;

    private final EtudiantRepository etudiantRepository;

    private static final String CARACTERES =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private static final SecureRandom RANDOM = new SecureRandom();

    private final CarteRepository carteRepository;

    @Override
    public void run(String... args) throws Exception {

        log.debug("Debut initialisation des etudiants");

        long nbEtudiants = etudiantRepository.count();

        log.info("Le nombre d'etudiants est : {}", nbEtudiants);

        if (nbEtudiants == 0) {

            log.warn("Pas d'etudiants");
            log.warn("Debut creation automatique de {} etudiants",
                    nbEtudiantToCreate);

            for (int i = 0; i < nbEtudiantToCreate; i++) {

                Etudiant e = generateEtudiant(nbEtudiantToCreate + 1);

                // Generation de la date de naissance
                e.setDateNaissance(genererDateNaissance());

                // Generation du mot de passe
                e.setMotDePasse(genererMotDePasse());

                // Premiere sauvegarde pour obtenir l'identifiant
                e = etudiantRepository.save(e);

                // Generation de l'email avec l'identifiant
                e.setEmail(genererEmail(e));

                // Deuxieme sauvegarde pour enregistrer l'email
                etudiantRepository.save(e);

                log.info("Etudiant genere : {}", e);
            }

        } else {
            log.warn("Il existe deja des etudiants en base, pas d'initialisation");
        }

        Etudiant eAvecCarte=generateEtudiant(nbEtudiantToCreate+1);
        eAvecCarte.setMotDePasse(genererMotDePasse());
        LocalDate  debut = LocalDate.now();
        LocalDate fin = LocalDate.of(2027, 11,12);
        Carte carte = Carte.builder()
                .numero("322312")
                .dateEmission(debut)
                .dateExpiration(fin)
                .etudiant(eAvecCarte)
                .build();

        etudiantRepository.save(eAvecCarte);
        carteRepository.save(carte);

    }

    private Etudiant generateEtudiant(Integer num) {

        log.debug("Creation aleatoire d'un etudiant");

        Etudiant e = new Etudiant();

        String[] nomTab;
        String[] prenomsTab;
        Genre genre;

        if (Math.random() < tauxSn) {

            e.setSenegalais(true);
            nomTab = DataGenUtils.NOMS_SN;

            if (Math.random() < tauxHomme) {
                prenomsTab = DataGenUtils.PRENOM_M_SN;
                genre = Genre.MASCULIN;
            } else {
                prenomsTab = DataGenUtils.PRENOM_F_SN;
                genre = Genre.FEMININ;
            }

        } else {

            e.setSenegalais(false);
            nomTab = DataGenUtils.NOMS_AFR;

            if (Math.random() < tauxHomme) {
                prenomsTab = DataGenUtils.PRENOM_M_AFR;
                genre = Genre.MASCULIN;
            } else {
                prenomsTab = DataGenUtils.PRENOM_F_AFR;
                genre = Genre.FEMININ;
            }
        }

        e.setPrenom(randomValue(prenomsTab));
        e.setNom(randomValue(nomTab));
        e.setGenre(genre);

        return e;
    }

    // Generation d'une date de naissance entre 22 et 35 ans
    private LocalDate genererDateNaissance() {

        LocalDate aujourdHui = LocalDate.now();

        LocalDate dateMin = aujourdHui.minusYears(35);
        LocalDate dateMax = aujourdHui.minusYears(22);

        long nombreJours = ChronoUnit.DAYS.between(dateMin, dateMax);

        long joursAleatoires = ThreadLocalRandom.current()
                .nextLong(nombreJours + 1);

        return dateMin.plusDays(joursAleatoires);
    }

    // Generation de l'email avec le prenom, nom et identifiant
    private String genererEmail(Etudiant e) {

        return (
                e.getPrenom().substring(0, 1)
                        + e.getNom()
                        + e.getId()
                        + "@ept.edu.sn"
        ).toLowerCase(Locale.ROOT);
    }

    // Generation d'un mot de passe de 5 caracteres
    private String genererMotDePasse() {

        StringBuilder motDePasse = new StringBuilder();

        for (int i = 0; i < 5; i++) {

            int index = RANDOM.nextInt(CARACTERES.length());

            motDePasse.append(CARACTERES.charAt(index));
        }

        return motDePasse.toString();
    }

    // Selection aleatoire d'une valeur dans un tableau
    private String randomValue(String[] tab) {

        int pos = ThreadLocalRandom.current().nextInt(tab.length);

        return tab[pos];
    }
}
