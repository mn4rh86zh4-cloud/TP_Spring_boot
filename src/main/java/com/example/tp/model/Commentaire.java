package com.example.tp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Commentaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le texte est obligatoire")
    @Size(max = 1000, message = "Le texte ne peut pas dépasser 1000 caractères")
    private String texte;

    @NotBlank(message = "L'auteur est obligatoire")
    @Size(min = 2, max = 50, message = "L'auteur doit contenir entre 2 et 50 caractères")
    private String auteur;

    @ManyToOne
    @JoinColumn(name = "article_id")
    @JsonIgnore
    private Article article;
}
