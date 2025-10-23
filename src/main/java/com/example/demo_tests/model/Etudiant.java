package com.example.demo_tests.model;

import jakarta.persistence.*;

/**
 * Représente un étudiant
 */
@Entity
@Table(name = "etudiants")
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String email;
    private Integer age;

    // Constructeurs
    public Etudiant() {}

    public Etudiant(String nom, String email, Integer age) {
        this.nom = nom;
        this.email = email;
        this.age = age;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}
