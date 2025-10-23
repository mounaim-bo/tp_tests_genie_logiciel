package com.example.demo_tests;

import com.example.demo_tests.model.Etudiant;
import com.example.demo_tests.repository.EtudiantRepository;
import com.example.demo_tests.service.EtudiantService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * ════════════════════════════════════════════════════
 *         🧪 TESTS DE RÉGRESSION (2 tests)
 * ════════════════════════════════════════════════════
 *
 * QU'EST-CE QU'UN TEST DE RÉGRESSION ?
 * -------------------------------------
 * - Vérifie qu'une fonctionnalité qui MARCHAIT continue de marcher
 * - Protège contre les BUGS introduits par de nouvelles modifications
 * - Documente les bugs CORRIGÉS pour qu'ils ne reviennent pas
 *
 * SCÉNARIO TYPIQUE :
 * ------------------
 * 1. Un utilisateur signale un bug
 * 2. On corrige le bug
 * 3. On écrit un test de régression pour ce bug
 * 4. Si quelqu'un modifie le code et réintroduit le bug,
 *    le test échoue immédiatement !
 *
 * EXEMPLE CONCRET :
 * -----------------
 * BUG HISTORIQUE : Avant, l'application acceptait un âge = 15 ans
 * CORRECTION : On a ajouté la validation (âge >= 16)
 * TEST DE RÉGRESSION : Vérifie que le bug ne revient jamais
 */
@SpringBootTest
@AutoConfigureMockMvc
class TestRegression {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EtudiantService etudiantService;

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void nettoyerBase() {
        etudiantRepository.deleteAll();
        System.out.println("\n🧹 Base nettoyée");
    }


    // ═══════════════════════════════════════════════════
    // TEST RÉGRESSION 1 : Bug corrigé - Âge minimum
    // ═══════════════════════════════════════════════════
    @Test
    void regression1_bugAgeMinimum() throws Exception {
        System.out.println("\n🧪 TEST RÉGRESSION 1 : Bug corrigé - Âge minimum");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("📋 HISTORIQUE DU BUG :");
        System.out.println("   • Date : 15 janvier 2024");
        System.out.println("   • Problème : L'application acceptait des âges < 16 ans");
        System.out.println("   • Exemple : Un étudiant de 10 ans était accepté ❌");
        System.out.println("   • Correction : Ajout de validation (âge >= 16)");
        System.out.println("   • Ce test garantit que le bug ne revient JAMAIS");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // PRÉPARER : Étudiant avec âge invalide (15 ans)
        Etudiant etudiantInvalide = new Etudiant("Youssef", "youssef@test.com", 15);
        String json = objectMapper.writeValueAsString(etudiantInvalide);

        System.out.println("📤 Tentative de création avec âge = 15 ans...");

        // EXÉCUTER + VÉRIFIER : L'API doit REFUSER
        mockMvc.perform(post("/api/etudiants")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());  // ← Doit retourner 400 BAD REQUEST

        // VÉRIFIER : Aucun étudiant ne doit être en base
        assertEquals(0, etudiantRepository.count());

        System.out.println("✅ TEST RÉUSSI : Le bug ne revient pas !");
        System.out.println("   → L'âge invalide a été correctement rejeté");
        System.out.println("   → Aucun étudiant créé en base");
    }


    // ═══════════════════════════════════════════════════
    // TEST RÉGRESSION 2 : Bug corrigé - Âge maximum
    // ═══════════════════════════════════════════════════
    @Test
    void regression2_bugAgeMaximum() {
        System.out.println("\n🧪 TEST RÉGRESSION 2 : Bug corrigé - Âge maximum");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("📋 HISTORIQUE DU BUG :");
        System.out.println("   • Date : 20 janvier 2024");
        System.out.println("   • Problème : L'application acceptait des âges > 99 ans");
        System.out.println("   • Exemple : Un étudiant de 150 ans était accepté ❌");
        System.out.println("   • Correction : Ajout de validation (âge <= 99)");
        System.out.println("   • Ce test garantit que le bug ne revient JAMAIS");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // PRÉPARER : Étudiant avec âge trop élevé (150 ans)
        Etudiant etudiantTropVieux = new Etudiant("Hassan", "hassan@test.com", 150);

        System.out.println("📤 Tentative de création avec âge = 150 ans...");

        // EXÉCUTER + VÉRIFIER : Le service doit REFUSER
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            etudiantService.creerEtudiant(etudiantTropVieux);
        });

        // VÉRIFIER le message d'erreur
        assertEquals("L'âge doit être entre 16 et 99", exception.getMessage());

        // VÉRIFIER : Aucun étudiant en base
        assertEquals(0, etudiantRepository.count());

        System.out.println("✅ TEST RÉUSSI : Le bug ne revient pas !");
        System.out.println("   → L'âge > 99 a été correctement rejeté");
        System.out.println("   → Message d'erreur : " + exception.getMessage());
    }
}


/*
════════════════════════════════════════════════════════════════
                  📚 RÉSUMÉ DES TESTS DE RÉGRESSION
════════════════════════════════════════════════════════════════

┌─────────────────┬──────────────────────────────────────────┐
│  TEST           │  BUG HISTORIQUE PROTÉGÉ                  │
├─────────────────┼──────────────────────────────────────────┤
│  Régression 1   │  Bug : Âge < 16 accepté                  │
│                 │  Corrigé le : 15 janvier 2024            │
│                 │  Test : Vérifie que âge < 16 est refusé  │
├─────────────────┼──────────────────────────────────────────┤
│  Régression 2   │  Bug : Âge > 99 accepté                  │
│                 │  Corrigé le : 20 janvier 2024            │
│                 │  Test : Vérifie que âge > 99 est refusé  │
└─────────────────┴──────────────────────────────────────────┘

🎯 POURQUOI LES TESTS DE RÉGRESSION ?
   ✓ Empêchent les bugs corrigés de revenir
   ✓ Documentent les bugs historiques
   ✓ Protègent contre les modifications futures
   ✓ Donnent confiance lors des modifications

📖 HISTOIRE TYPIQUE D'UN TEST DE RÉGRESSION :

   1. 🐛 JANVIER : Un utilisateur signale "J'ai créé un étudiant de 10 ans !"
   2. 🔧 Le développeur ajoute la validation : if (age < 16) throw error
   3. ✅ Le bug est corrigé
   4. 🧪 On écrit CE TEST pour qu'il ne revienne jamais
   5. 📅 MARS : Un autre développeur modifie le code
   6. 🚨 Si la modification réintroduit le bug → le test échoue !
   7. ✅ Le bug est détecté immédiatement

🔍 DIFFÉRENCES ENTRE LES 3 TYPES DE TESTS :

   ┌──────────────────┬─────────────────────────────────┐
   │ TESTS UNITAIRES  │ Testent UNE classe (avec mocks) │
   │                  │ Rapides, isolés                 │
   ├──────────────────┼─────────────────────────────────┤
   │ TESTS            │ Testent TOUT ensemble           │
   │ D'INTÉGRATION    │ Avec vraie base de données      │
   ├──────────────────┼─────────────────────────────────┤
   │ TESTS DE         │ Vérifient que les BUGS CORRIGÉS│
   │ RÉGRESSION       │ ne reviennent pas               │
   └──────────────────┴─────────────────────────────────┘

💡 BONNE PRATIQUE :
   Chaque fois qu'on corrige un bug, on ajoute un test de
   régression pour ce bug. Ainsi, si quelqu'un réintroduit
   le même bug dans le futur, le test échouera immédiatement !

📝 COMMENT EXÉCUTER CES TESTS ?

   Dans votre IDE :
   - Clic droit sur TestRegression.java
   - Sélectionner "Run TestRegression"

   En ligne de commande :
   mvn test -Dtest=TestRegression

   Résultat attendu :
   ✅ TEST RÉGRESSION 1 : PASSED (âge < 16 refusé)
   ✅ TEST RÉGRESSION 2 : PASSED (âge > 99 refusé)

🎓 CE QUE CES TESTS GARANTISSENT :
   - Personne ne pourra supprimer la validation d'âge par accident
   - Si quelqu'un change la logique et casse la validation,
     les tests échoueront immédiatement
   - Les futurs développeurs sauront pourquoi ces validations existent
*/