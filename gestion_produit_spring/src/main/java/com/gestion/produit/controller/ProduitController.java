package com.gestion.produit.controller;

import com.gestion.produit.model.Produit;
import com.gestion.produit.service.ProduitService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/produits")
public class ProduitController {

    private final ProduitService produitService;

    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("produits", produitService.listerProduits());
        return "produits/liste";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model, RedirectAttributes ra) {
        return produitService.voirProduit(id)
            .map(p -> { model.addAttribute("produit", p); return "produits/detail"; })
            .orElseGet(() -> {
                ra.addFlashAttribute("erreur", "Produit introuvable.");
                return "redirect:/produits";
            });
    }

    @GetMapping("/ajouter")
    public String afficherFormulaireAjout(Model model) {
        model.addAttribute("produit", new Produit());
        model.addAttribute("action", "Ajouter");
        return "produits/form";
    }

    @PostMapping("/ajouter")
    public String ajouter(@Valid @ModelAttribute Produit produit,
                          BindingResult result, Model model,
                          RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("action", "Ajouter");
            return "produits/form";
        }
        produitService.ajouterProduit(produit);
        ra.addFlashAttribute("succes", "Produit « " + produit.getNom() + " » ajouté avec succès.");
        return "redirect:/produits";
    }

    @GetMapping("/{id}/modifier")
    public String afficherFormulaireModification(@PathVariable Long id, Model model, RedirectAttributes ra) {
        return produitService.voirProduit(id)
            .map(p -> {
                model.addAttribute("produit", p);
                model.addAttribute("action", "Modifier");
                return "produits/form";
            })
            .orElseGet(() -> {
                ra.addFlashAttribute("erreur", "Produit introuvable.");
                return "redirect:/produits";
            });
    }

    @PostMapping("/{id}/modifier")
    public String modifier(@PathVariable Long id,
                           @Valid @ModelAttribute Produit produit,
                           BindingResult result, Model model,
                           RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("action", "Modifier");
            return "produits/form";
        }
        produitService.modifierProduit(id, produit);
        ra.addFlashAttribute("succes", "Produit modifié avec succès.");
        return "redirect:/produits";
    }

    @GetMapping("/{id}/supprimer")
    public String afficherConfirmationSuppression(@PathVariable Long id, Model model, RedirectAttributes ra) {
        return produitService.voirProduit(id)
            .map(p -> { model.addAttribute("produit", p); return "produits/confirmer-suppression"; })
            .orElseGet(() -> {
                ra.addFlashAttribute("erreur", "Produit introuvable.");
                return "redirect:/produits";
            });
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id, RedirectAttributes ra) {
        produitService.voirProduit(id).ifPresent(p -> {
            produitService.supprimerProduit(id);
            ra.addFlashAttribute("succes", "Produit « " + p.getNom() + " » supprimé.");
        });
        return "redirect:/produits";
    }
}
