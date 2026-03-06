package org.example;

import ma.projet.classes.Produit;
import ma.projet.service.ProduitService;

import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main(String[] args) {
    ProduitService produitService = new ProduitService();

    List<Produit> produits = produitService.findByCategorie(1);

    for (Produit p : produits) {
    System.out.println("Référence : " + p.getReference() + " | Prix : " + p.getPrix());
}
}
}
