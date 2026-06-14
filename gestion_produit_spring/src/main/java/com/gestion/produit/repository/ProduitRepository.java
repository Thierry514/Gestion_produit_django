package com.gestion.produit.repository;

import com.gestion.produit.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    List<Produit> findAllByOrderByDateAjoutDesc();

    List<Produit> findByNomContainingIgnoreCase(String nom);

    boolean existsByNom(String nom);
}
