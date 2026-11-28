package com.ecommerce.api.dto;

import com.ecommerce.api.model.TypeProduit;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProduitRequest(
        @NotBlank(message = "Le nom est obligatoire")
        String nom,

        String description,

        @NotNull(message = "Le prix est obligatoire")
        @Positive(message = "Le prix doit être strictement positif")
        BigDecimal prix,

        @NotNull(message = "Le type de produit est obligatoire")
        TypeProduit type
) {}