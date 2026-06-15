package com.example.tp.service;

import com.example.tp.model.Article;
import com.example.tp.model.Commentaire;
import com.example.tp.repository.ArticleRepository;
import com.example.tp.repository.CommentaireRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlogService {

    @Autowired
    private ArticleRepository articleRepository;

    @Autowired
    private CommentaireRepository commentaireRepository;

    public List<Article> obtenirTousLesArticles() {
        return articleRepository.findAll();
    }

    public Article creerArticle(Article article) {
        return articleRepository.save(article);
    }

    public Optional<Article> obtenirArticleParId(Long id) {
        return articleRepository.findById(id);
    }

    public Article modifierArticle(Long id, Article modifie) {
        Article existant = articleRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Article introuvable avec l'id : " + id));
        existant.setTitre(modifie.getTitre());
        existant.setContenu(modifie.getContenu());
        return articleRepository.save(existant);
    }

    public void supprimerArticle(Long id) {
        if (!articleRepository.existsById(id)) {
            throw new EntityNotFoundException("Article introuvable avec l'id : " + id);
        }
        articleRepository.deleteById(id);
    }

    public Commentaire ajouterCommentaire(Long articleId, Commentaire commentaire) {
        Article article = articleRepository.findById(articleId)
            .orElseThrow(() -> new EntityNotFoundException("Article introuvable avec l'id : " + articleId));
        commentaire.setArticle(article);
        return commentaireRepository.save(commentaire);
    }

    public void supprimerCommentaire(Long commentaireId) {
        if (!commentaireRepository.existsById(commentaireId)) {
            throw new EntityNotFoundException("Commentaire introuvable avec l'id : " + commentaireId);
        }
        commentaireRepository.deleteById(commentaireId);
    }
}
