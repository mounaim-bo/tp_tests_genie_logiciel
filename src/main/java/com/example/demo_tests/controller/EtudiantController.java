package com.example.demo_tests.controller;

import com.example.demo_tests.model.Etudiant;
import com.example.demo_tests.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @PostMapping
    public ResponseEntity<?> creerEtudiant(@RequestBody Etudiant etudiant) {
        try {
            Etudiant nouveau = etudiantService.creerEtudiant(etudiant);
            return ResponseEntity.status(HttpStatus.CREATED).body(nouveau);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Etudiant>> obtenirTous() {
        return ResponseEntity.ok(etudiantService.obtenirTous());
    }
}
