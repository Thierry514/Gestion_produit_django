package com.gestion.produit.service;

import com.gestion.produit.model.Produit;
import java.util.List;
import java.util.Optional;

public interface ProduitService {
    List<Produit> listerProduits();
    Optional<Produit> voirProduit(Long id);
    Produit ajouterProduit(Produit produit);
    Produit modifierProduit(Long id, Produit produit);
    void supprimerProduit(Long id);
}
