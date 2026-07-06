package com.budget;

public abstract class Transaction {
    String nom;
    double montant;

    public Transaction(String nom, double montant) {
        if (montant < 0)
            throw new IllegalArgumentException("Le montant ne peut pas être négatif");
        this.nom = nom;
        this.montant = montant;
    }

    public String getNom() {
        return nom;
    }

    public double getMontant() {
        return montant;
    }

    public abstract double getMontantSigne();

}
