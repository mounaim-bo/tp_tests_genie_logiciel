package com.example.demo_tests;

import com.example.demo_tests.model.Etudiant;
import com.example.demo_tests.repository.EtudiantRepository;
import com.example.demo_tests.service.EtudiantService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * ════════════════════════════════════════════════════
 *           🧪 TESTS UNITAIRES (2 tests)
 * ════════════════════════════════════════════════════
 *
 * QU'EST-CE QU'UN TEST UNITAIRE ?
 * --------------------------------
 * - Teste UNE SEULE classe (ici : EtudiantService)
 * - N'utilise PAS de base de données réelle
 * - Utilise des MOCKS (faux objets)
 * - Très RAPIDE (millisecondes)
 *
 * POURQUOI ?
 * ----------
 * - Tester la logique métier isolément
 * - Vérifier que les validations fonctionnent
 *
 * EXEMPLE CONCRET :
 * -----------------
 * On teste si le service refuse un âge < 16 ans
 * SANS avoir besoin d'une vraie base de données !
 */
class TestUnitaire {

    @Mock  // ← Crée un FAUX repository (pas de vraie base)
    private EtudiantRepository etudiantRepository;

    @InjectMocks  // ← Injecte le mock dans le service
    private EtudiantService etudiantService;

    @BeforeEach
    void initialiser() {
        MockitoAnnotations.openMocks(this);
        System.out.println("\n🔧 Initialisation des mocks");
    }


    // ═══════════════════════════════════════════════════
    // TEST UNITAIRE 1 : Créer un étudiant VALIDE
    // ═══════════════════════════════════════════════════
    @Test
    void test1_creerEtudiantValide() {
        System.out.println("\n🧪 TEST UNITAIRE 1 : Créer un étudiant valide (âge = 20)");

        // ÉTAPE 1 : PRÉPARER (Arrange)
        Etudiant ahmed = new Etudiant("Ahmed", "ahmed@test.com", 20);

        // On programme le MOCK : "Quand on sauvegarde, retourne l'étudiant"
        when(etudiantRepository.save(any(Etudiant.class))).thenReturn(ahmed);

        // ÉTAPE 2 : EXÉCUTER (Act)
        Etudiant resultat = etudiantService.creerEtudiant(ahmed);

        // ÉTAPE 3 : VÉRIFIER (Assert)
        assertNotNull(resultat);  // Le résultat n'est pas null
        assertEquals("Ahmed", resultat.getNom());  // Le nom est correct

        // Vérifier que save() a été appelé 1 fois
        verify(etudiantRepository, times(1)).save(any(Etudiant.class));

        System.out.println("✅ TEST RÉUSSI : L'étudiant valide a été créé");
        System.out.println("   → Nom : " + resultat.getNom());
        System.out.println("   → Âge : " + resultat.getAge());
    }


    // ═══════════════════════════════════════════════════
    // TEST UNITAIRE 2 : Refuser un âge INVALIDE
    // ═══════════════════════════════════════════════════
    @Test
    void test2_refuserAgeInvalide() {
        System.out.println("\n🧪 TEST UNITAIRE 2 : Refuser un âge invalide (âge = 15)");

        // ÉTAPE 1 : PRÉPARER
        Etudiant etudiantTropJeune = new Etudiant("Youssef", "youssef@test.com", 15);

        // ÉTAPE 2 : EXÉCUTER + VÉRIFIER
        // On s'attend à ce qu'une exception soit lancée
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            etudiantService.creerEtudiant(etudiantTropJeune);
        });

        // ÉTAPE 3 : VÉRIFIER LE MESSAGE D'ERREUR
        assertEquals("L'âge doit être entre 16 et 99", exception.getMessage());

        // Vérifier que save() n'a JAMAIS été appelé
        verify(etudiantRepository, never()).save(any());

        System.out.println("✅ TEST RÉUSSI : L'âge invalide a été rejeté");
        System.out.println("   → Message d'erreur : " + exception.getMessage());
    }
}


/*
════════════════════════════════════════════════════════════════
                    📚 RÉSUMÉ DES TESTS UNITAIRES
════════════════════════════════════════════════════════════════

┌─────────────────┬──────────────────────────────────────────┐
│  CE QU'ON TESTE │  POURQUOI C'EST IMPORTANT                │
├─────────────────┼──────────────────────────────────────────┤
│  Test 1         │  Vérifie que la création normale marche │
│  (âge valide)   │  Âge = 20 ✅ → Doit être accepté         │
├─────────────────┼──────────────────────────────────────────┤
│  Test 2         │  Vérifie que la validation marche       │
│  (âge invalide) │  Âge = 15 ❌ → Doit être rejeté          │
└─────────────────┴──────────────────────────────────────────┘

🎯 AVANTAGES DES TESTS UNITAIRES :
   ✓ Très rapides (pas de base de données)
   ✓ Isolent la logique métier
   ✓ Faciles à déboguer

🔍 CE QU'ON VÉRIFIE :
   ✓ Le service accepte les données valides
   ✓ Le service rejette les données invalides
   ✓ Les méthodes du repository sont appelées correctement
*/
