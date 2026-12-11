package sn.edu.ept.milia.ScolariteApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.edu.ept.milia.ScolariteApi.dto.EtudiantSimple;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;

    public List<Etudiant> getAllEtudiants(){

        return etudiantRepository.findAll();
    }

    public Optional<Etudiant> findById(Integer id){
        return etudiantRepository.findById(id);
    }

    public void creerEtudiant(Etudiant etudiant){
        System.out.println(etudiant.toString());
        Etudiant etudiant1 = new Etudiant();
        etudiant1.setNom(etudiant.getNom());
        etudiant1.setPrenom(etudiant.getPrenom());
        etudiant1.setAdresse(etudiant.getAdresse());
        etudiant1.setDateModification(etudiant.getDateModification());
        etudiant1.setDateNaissance(etudiant.getDateNaissance());
        etudiant1.setGenre(etudiant.getGenre());
        etudiant1.setMotDePasse(etudiant.getMotDePasse());

        etudiantRepository.save(etudiant);
    }

    public Etudiant modifierEtudiant (Integer id, Etudiant etudiantNew){
        Etudiant etudiant = etudiantRepository.findById(id).orElseThrow(()->
                new RuntimeException("don't exist"));
        etudiant.setNom(etudiantNew.getNom());
        etudiant.setPrenom(etudiantNew.getPrenom());
        etudiant.setAdresse(etudiantNew.getAdresse());
        etudiant.setDateModification(etudiantNew.getDateModification());
        etudiant.setDateNaissance(etudiantNew.getDateNaissance());
        etudiant.setGenre(etudiantNew.getGenre());


        Etudiant modif=etudiantRepository.save(etudiantNew);
        return  modif;

    }

    public List<EtudiantSimple> search(String txt) {
        List<Etudiant> etudiants;

        if (txt == null || txt.isBlank()) {
            etudiants = getAllEtudiants();
        } else {
            etudiants = etudiantRepository.search(txt);
        }

        List<EtudiantSimple> results = etudiants.stream()
                .map(EtudiantSimple::from)
                .toList();

        return results;
        }






}


