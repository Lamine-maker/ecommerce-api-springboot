package com.ecommerce.api.dto;

import com.ecommerce.api.model.Produit;
import com.ecommerce.api.model.TypeProduit;

import java.math.BigDecimal;

public record ProduitResponse(
        Long id,
        String nom,
        String description,
        BigDecimal prix,
        TypeProduit type
) {
    public static ProduitResponse fromEntity(Produit produit) {
        return new ProduitResponse(
                produit.getId(),
                produit.getNom(),
                produit.getDescription(),
                produit.getPrix(),
                produit.getType()
        );
    }
}