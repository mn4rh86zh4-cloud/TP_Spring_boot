package com.example.tp.controller;

import com.example.tp.model.Produit;
import com.example.tp.service.ProduitService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitRestControleur {

    @Autowired
    private ProduitService service;

    @GetMapping
    public List<Produit> obtenirTous() {
        return service.obtenirTousLesProduits();
    }

    @PostMapping
    public ResponseEntity<Produit> creer(@Valid @RequestBody Produit produit) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.creerProduit(produit));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produit> obtenirParId(@PathVariable Long id) {
        return service.obtenirProduitParId(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produit> modifier(@PathVariable Long id,
                                            @Valid @RequestBody Produit produit) {
        return ResponseEntity.ok(service.modifierProduit(id, produit));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        service.supprimerProduit(id);
        return ResponseEntity.noContent().build();
    }
}
