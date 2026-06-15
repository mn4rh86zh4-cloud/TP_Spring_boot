package com.example.tp.service;

import com.example.tp.model.Produit;
import com.example.tp.repository.ProduitRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProduitService {

    @Autowired
    private ProduitRepository repository;

    public List<Produit> obtenirTousLesProduits() {
        return repository.findAll();
    }

    public Produit creerProduit(Produit produit) {
        return repository.save(produit);
    }

    public Optional<Produit> obtenirProduitParId(Long id) {
        return repository.findById(id);
    }

    public Produit modifierProduit(Long id, Produit modifie) {
        Produit existant = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Produit introuvable avec l'id : " + id));
        existant.setNom(modifie.getNom());
        existant.setPrix(modifie.getPrix());
        existant.setDescription(modifie.getDescription());
        return repository.save(existant);
    }

    public void supprimerProduit(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Produit introuvable avec l'id : " + id);
        }
        repository.deleteById(id);
    }
}
