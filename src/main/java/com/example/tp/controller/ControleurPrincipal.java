package com.example.tp.controller;

import com.example.tp.model.Article;
import com.example.tp.model.Commentaire;
import com.example.tp.model.Produit;
import com.example.tp.service.BlogService;
import com.example.tp.service.ProduitService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ControleurPrincipal {

    @Autowired
    private ProduitService produitService;

    @Autowired
    private BlogService blogService;

    @GetMapping("/")
    public String accueil() {
        return "accueil";
    }

    @GetMapping("/products")
    public String listerProduits(Model model) {
        model.addAttribute("produits", produitService.obtenirTousLesProduits());
        model.addAttribute("nouveauProduit", new Produit());
        return "produits";
    }

    @PostMapping("/products/add")
    public String ajouterProduit(@Valid @ModelAttribute("nouveauProduit") Produit produit,
                                 BindingResult resultat,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (resultat.hasErrors()) {
            model.addAttribute("produits", produitService.obtenirTousLesProduits());
            return "produits";
        }
        produitService.creerProduit(produit);
        redirectAttributes.addFlashAttribute("messageSucces", "Produit ajouté avec succès !");
        return "redirect:/products";
    }

    @GetMapping("/products/{id}/edit")
    public String formulaireModifierProduit(@PathVariable Long id, Model model) {
        produitService.obtenirProduitParId(id).ifPresent(p -> model.addAttribute("produit", p));
        return "produit-editer";
    }

    @PostMapping("/products/{id}/edit")
    public String modifierProduit(@PathVariable Long id,
                                  @Valid @ModelAttribute("produit") Produit produit,
                                  BindingResult resultat,
                                  RedirectAttributes redirectAttributes) {
        if (resultat.hasErrors()) {
            return "produit-editer";
        }
        produitService.modifierProduit(id, produit);
        redirectAttributes.addFlashAttribute("messageSucces", "Produit modifié avec succès !");
        return "redirect:/products";
    }

    @PostMapping("/products/{id}/delete")
    public String supprimerProduit(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        produitService.supprimerProduit(id);
        redirectAttributes.addFlashAttribute("messageSucces", "Produit supprimé avec succès !");
        return "redirect:/products";
    }

    @GetMapping("/blog")
    public String listerArticles(Model model) {
        model.addAttribute("articles", blogService.obtenirTousLesArticles());
        model.addAttribute("nouvelArticle", new Article());
        return "blog";
    }

    @PostMapping("/blog/add")
    public String ajouterArticle(@Valid @ModelAttribute("nouvelArticle") Article article,
                                 BindingResult resultat,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        if (resultat.hasErrors()) {
            model.addAttribute("articles", blogService.obtenirTousLesArticles());
            return "blog";
        }
        blogService.creerArticle(article);
        redirectAttributes.addFlashAttribute("messageSucces", "Article publié avec succès !");
        return "redirect:/blog";
    }

    @GetMapping("/blog/{id}")
    public String voirArticle(@PathVariable Long id, Model model) {
        model.addAttribute("nouveauCommentaire", new Commentaire());
        blogService.obtenirArticleParId(id).ifPresent(article -> model.addAttribute("article", article));
        return "article-detail";
    }

    @PostMapping("/blog/{id}/comment")
    public String ajouterCommentaire(@PathVariable Long id,
                                     @Valid @ModelAttribute("nouveauCommentaire") Commentaire commentaire,
                                     BindingResult resultat,
                                     Model model,
                                     RedirectAttributes redirectAttributes) {
        if (resultat.hasErrors()) {
            blogService.obtenirArticleParId(id).ifPresent(article -> model.addAttribute("article", article));
            return "article-detail";
        }
        blogService.ajouterCommentaire(id, commentaire);
        redirectAttributes.addFlashAttribute("messageSucces", "Commentaire ajouté !");
        return "redirect:/blog/" + id;
    }

    @PostMapping("/blog/{id}/delete")
    public String supprimerArticle(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        blogService.supprimerArticle(id);
        redirectAttributes.addFlashAttribute("messageSucces", "Article supprimé avec succès !");
        return "redirect:/blog";
    }
}
