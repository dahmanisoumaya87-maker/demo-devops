package com.example.user_crud.repository;

import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Recherche par email
    Optional<User> findByEmail(String email);
    // Vérifie si un email existe
    boolean existsByEmail(String email);
// Recherche par nom (contient)
List<User> findByNomContainingIgnoreCase(String nom);
    // Recherche par nom et prénom
    List<User> findByNomAndPrenom(String nom, String prenom);
}
