package com.budget;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TransactionTest {

    @Test
    public void testDepenseMontantSigne() {
        Depense d = new Depense("Loyer", 900.0);
        assertEquals(-900.0, d.getMontantSigne());
    }

    @Test
    public void testDepenseGetNom() {
        Depense d = new Depense("Loyer", 900.0);
        assertEquals("Loyer", d.getNom());
    }

    @Test
    public void testDepenseMontantNegatif() {
        assertThrows(IllegalArgumentException.class, () ->{
            new Depense("Bizarre", -50.0);
        });
    }

    @Test
    public void testRevenuMontantSigne() {
        Revenu r = new Revenu("Salaire", 1200.0);
        assertEquals(1200.0, r.getMontantSigne());
    }

    @Test
    public void testRevenuGetNom() {
        Revenu r = new Revenu("Salaire", 1200.0);
        assertEquals("Salaire", r.getNom());
    }

    @Test
    public void testRevenuMontantNegatif() {
        assertThrows(IllegalArgumentException.class, () ->{
            new Revenu("Louche", -50.0);
        });
    }

}