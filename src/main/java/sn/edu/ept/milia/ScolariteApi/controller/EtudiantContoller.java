package sn.edu.ept.milia.ScolariteApi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.ept.milia.ScolariteApi.dto.EtudiantSimple;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.services.EtudiantService;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/etudiants")
public class EtudiantContoller {

    private final EtudiantService etudiantService;


    @Operation(summary = "Listes des etudiant",
    description = "Retoune la liste de tous les etudiants de l'ecole")
    @GetMapping
    public List<EtudiantSimple> getAll(@RequestParam(required = false) String search){
        return etudiantService.search(search);
    }

    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Integer id){
        Optional<Etudiant> res=etudiantService.findById(id);
        if(res.isPresent()){
            Etudiant etudiant=res.get();
            return  etudiant;
        }
        return null;
    }


    @PostMapping
    public ResponseEntity<String> creer (@RequestBody Etudiant etudiant){
        etudiantService.creerEtudiant(etudiant);
        return ResponseEntity.status(HttpStatus.CREATED).body("success");

    }

    @PutMapping
    public ResponseEntity<Etudiant>modifier(@RequestParam Integer id, @RequestBody Etudiant etudiant1){
        Etudiant etudiantmodif = etudiantService.modifierEtudiant(id, etudiant1);
        return ResponseEntity.status(HttpStatus.OK).body(etudiantmodif);

    }



}

