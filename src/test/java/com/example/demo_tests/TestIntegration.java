package com.example.demo_tests;

import com.example.demo_tests.model.Etudiant;
import com.example.demo_tests.repository.EtudiantRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * ════════════════════════════════════════════════════
 *        🧪 TESTS D'INTÉGRATION (2 tests)
 * ════════════════════════════════════════════════════
 *
 * QU'EST-CE QU'UN TEST D'INTÉGRATION ?
 * -------------------------------------
 * - Teste TOUTE L'APPLICATION ensemble :
 *   Controller → Service → Repository → Base de données
 * - Utilise une VRAIE base de données (H2 en mémoire)
 * - Simule des requêtes HTTP (comme Postman)
 * - Plus LENT que les tests unitaires
 *
 * POURQUOI ?
 * ----------
 * - Vérifier que tous les composants fonctionnent ensemble
 * - Tester le comportement RÉEL de l'API
 * - Détecter les problèmes de connexion entre les couches
 *
 * EXEMPLE CONCRET :
 * -----------------
 * On envoie vraiment une requête POST /api/etudiants
 * et on vérifie que l'étudiant est bien sauvegardé en base !
 */
@SpringBootTest  // ← Lance TOUTE l'application
@AutoConfigureMockMvc  // ← Configure MockMvc pour simuler HTTP
class TestIntegration {

    @Autowired
    private MockMvc mockMvc;  // ← Simule les requêtes HTTP

    @Autowired
    private EtudiantRepository etudiantRepository;  // ← VRAIE base de données

    @Autowired
    private ObjectMapper objectMapper;  // ← Convertit Java ↔ JSON

    @BeforeEach
    void nettoyerBase() {
        etudiantRepository.deleteAll();  // Vider la base avant chaque test
        System.out.println("\n🧹 Base de données nettoyée");
    }


    // ═══════════════════════════════════════════════════
    // TEST INTÉGRATION 1 : Créer un étudiant via API
    // ═══════════════════════════════════════════════════
    @Test
    void test1_creerEtudiantViaAPI() throws Exception {
        System.out.println("\n🧪 TEST INTÉGRATION 1 : POST /api/etudiants");

        // ÉTAPE 1 : PRÉPARER
        Etudiant ahmed = new Etudiant("Ahmed", "ahmed@test.com", 20);
        String ahmedJson = objectMapper.writeValueAsString(ahmed);

        System.out.println("📤 Envoi d'une requête POST avec : " + ahmedJson);

        // ÉTAPE 2 : EXÉCUTER + VÉRIFIER
        mockMvc.perform(post("/api/etudiants")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(ahmedJson))
                .andExpect(status().isCreated())  // ← Vérifie : 201 CREATED
                .andExpect(jsonPath("$.nom").value("Ahmed"))  // ← Vérifie le nom
                .andExpect(jsonPath("$.email").value("ahmed@test.com"))
                .andExpect(jsonPath("$.age").value(20))
                .andExpect(jsonPath("$.id").exists());  // ← Un ID a été généré

        // ÉTAPE 3 : VÉRIFIER DANS LA BASE DE DONNÉES
        assertThat(etudiantRepository.findAll()).hasSize(1);

        System.out.println("✅ TEST RÉUSSI : L'étudiant est en base !");
        System.out.println("   → Nombre d'étudiants en base : " + etudiantRepository.count());
    }


    // ═══════════════════════════════════════════════════
    // TEST INTÉGRATION 2 : Récupérer tous les étudiants
    // ═══════════════════════════════════════════════════
    @Test
    void test2_recupererTousLesEtudiants() throws Exception {
        System.out.println("\n🧪 TEST INTÉGRATION 2 : GET /api/etudiants");

        // ÉTAPE 1 : PRÉPARER - Ajouter 2 étudiants en base
        etudiantRepository.save(new Etudiant("Ahmed", "ahmed@test.com", 20));
        etudiantRepository.save(new Etudiant("Fatima", "fatima@test.com", 22));

        System.out.println("📊 2 étudiants ajoutés en base");
        System.out.println("📤 Envoi d'une requête GET /api/etudiants");

        // ÉTAPE 2 : EXÉCUTER + VÉRIFIER
        mockMvc.perform(get("/api/etudiants"))
                .andExpect(status().isOk())  // ← Vérifie : 200 OK
                .andExpect(jsonPath("$.length()").value(2))  // ← 2 étudiants retournés
                .andExpect(jsonPath("$[0].nom").value("Ahmed"))
                .andExpect(jsonPath("$[1].nom").value("Fatima"));

        System.out.println("✅ TEST RÉUSSI : Les 2 étudiants ont été récupérés !");
    }
}


/*
════════════════════════════════════════════════════════════════
                 📚 RÉSUMÉ DES TESTS D'INTÉGRATION
════════════════════════════════════════════════════════════════

┌─────────────────┬──────────────────────────────────────────┐
│  CE QU'ON TESTE │  DÉTAILS                                 │
├─────────────────┼──────────────────────────────────────────┤
│  Test 1         │  POST /api/etudiants                     │
│  (Créer)        │  → Envoie un JSON                        │
│                 │  → Vérifie la réponse HTTP               │
│                 │  → Vérifie que c'est sauvegardé en base  │
├─────────────────┼──────────────────────────────────────────┤
│  Test 2         │  GET /api/etudiants                      │
│  (Récupérer)    │  → Ajoute 2 étudiants en base            │
│                 │  → Envoie GET                            │
│                 │  → Vérifie qu'on reçoit bien les 2       │
└─────────────────┴──────────────────────────────────────────┘

🎯 AVANTAGES DES TESTS D'INTÉGRATION :
   ✓ Teste l'application de bout en bout
   ✓ Utilise une vraie base de données
   ✓ Détecte les problèmes de configuration
   ✓ Vérifie le comportement réel de l'API

🔍 CE QU'ON VÉRIFIE :
   ✓ Les requêtes HTTP fonctionnent
   ✓ Les données sont bien sauvegardées
   ✓ Les réponses JSON sont correctes
   ✓ Tous les composants communiquent bien

⚠️ DIFFÉRENCE AVEC LES TESTS UNITAIRES :
   Tests Unitaires  → Testent UNE classe (avec mocks)
   Tests Intégration → Testent TOUT (avec vraie base)
*/
