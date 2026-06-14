package com.gestion.produit.service;

import com.gestion.produit.model.Produit;
import com.gestion.produit.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProduitServiceImpl implements ProduitService {

    private final ProduitRepository produitRepository;

    public ProduitServiceImpl(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Produit> listerProduits() {
        return produitRepository.findAllByOrderByDateAjoutDesc();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Produit> voirProduit(Long id) {
        return produitRepository.findById(id);
    }

    @Override
    public Produit ajouterProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    @Override
    public Produit modifierProduit(Long id, Produit produitModifie) {
        Produit existant = produitRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produit introuvable : " + id));
        existant.setNom(produitModifie.getNom());
        existant.setDescription(produitModifie.getDescription());
        existant.setPrix(produitModifie.getPrix());
        existant.setStock(produitModifie.getStock());
        return produitRepository.save(existant);
    }

    @Override
    public void supprimerProduit(Long id) {
        produitRepository.deleteById(id);
    }
}
