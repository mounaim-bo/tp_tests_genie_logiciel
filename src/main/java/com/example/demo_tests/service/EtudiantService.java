package com.example.demo_tests.service;

import com.example.demo_tests.model.Etudiant;
import com.example.demo_tests.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EtudiantService {

    @Autowired
    private EtudiantRepository etudiantRepository;

    public Etudiant creerEtudiant(Etudiant etudiant) {
        if (etudiant.getAge() < 16 || etudiant.getAge() > 99) {
            throw new IllegalArgumentException("L'âge doit être entre 16 et 99");
        }
        return etudiantRepository.save(etudiant);
    }

    public List<Etudiant> obtenirTous() {
        return etudiantRepository.findAll();
    }
}
