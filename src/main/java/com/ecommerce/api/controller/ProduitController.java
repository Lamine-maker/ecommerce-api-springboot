package com.ecommerce.api.controller;

import com.ecommerce.api.dto.ProduitRequest;
import com.ecommerce.api.dto.ProduitResponse;
import com.ecommerce.api.model.TypeProduit;
import com.ecommerce.api.service.ProduitService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/produits")
public class ProduitController {

    private final ProduitService service;

    public ProduitController(ProduitService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProduitResponse> lister(@RequestParam(required = false) TypeProduit type) {
        return service.lister(type);
    }

    @GetMapping("/{id}")
    public ProduitResponse detail(@PathVariable Long id) {
        return service.trouver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProduitResponse creer(@Valid @RequestBody ProduitRequest req) {
        return service.creer(req);
    }

    @PutMapping("/{id}")
    public ProduitResponse modifier(@PathVariable Long id,
                                    @Valid @RequestBody ProduitRequest req) {
        return service.modifier(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable Long id) {
        service.supprimer(id);
    }
}