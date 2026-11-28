package com.ecommerce.api.service;

import com.ecommerce.api.dto.ProduitRequest;
import com.ecommerce.api.dto.ProduitResponse;
import com.ecommerce.api.exception.RessourceIntrouvableException;
import com.ecommerce.api.model.Produit;
import com.ecommerce.api.model.TypeProduit;
import com.ecommerce.api.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProduitService {

    private final ProduitRepository repository;

    public ProduitService(ProduitRepository repository) {
        this.repository = repository;
    }

    public List<ProduitResponse> lister(TypeProduit type) {
        List<Produit> produits = (type != null)
                ? repository.findByType(type)
                : repository.findAll();
        return produits.stream()
                .map(ProduitResponse::fromEntity)
                .toList();
    }

    public ProduitResponse trouver(Long id) {
        Produit produit = recupererEntite(id);
        return ProduitResponse.fromEntity(produit);
    }

    @Transactional
    public ProduitResponse creer(ProduitRequest req) {
        Produit produit = new Produit(req.nom(), req.description(), req.prix(), req.type());
        Produit sauvegarde = repository.save(produit);
        return ProduitResponse.fromEntity(sauvegarde);
    }

    @Transactional
    public ProduitResponse modifier(Long id, ProduitRequest req) {
        Produit produit = recupererEntite(id);
        produit.setNom(req.nom());
        produit.setDescription(req.description());
        produit.setPrix(req.prix());
        produit.setType(req.type());
        Produit misAJour = repository.save(produit);
        return ProduitResponse.fromEntity(misAJour);
    }

    @Transactional
    public void supprimer(Long id) {
        Produit produit = recupererEntite(id);
        repository.delete(produit);
    }

    private Produit recupererEntite(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Produit introuvable avec l'id : " + id));
    }
}