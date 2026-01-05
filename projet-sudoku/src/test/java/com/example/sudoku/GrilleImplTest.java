package com.example.sudoku;

import static org.junit.jupiter.api.Assertions.*;

import java.util.LinkedHashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Tests de GrilleImpl (écrits avant implémentation). */
class GrilleImplTest {

    private Set<ValeurDeCase> valeurs9;
    private Grille grille;

    @BeforeEach
    void setUp() {
        valeurs9 = new LinkedHashSet<>();
        for (char c = '1'; c <= '9'; c++) {
            valeurs9.add(new ValeurDeCaseAsChar(c));
        }
        grille = new GrilleImpl(9, valeurs9);
    }

    @Test
    @DisplayName("Initialisation: dimension et valeurs possibles")
    void testInit() {
        assertEquals(9, grille.getDimension());
        assertEquals(9, grille.getValeursPossibles().size());
        assertTrue(grille.getValeursPossibles().contains(new ValeurDeCaseAsChar('5')));
    }

    @Test
    @DisplayName("get/set Valeur: cas nominal + vider")
    void testSetGetVider() throws Exception {
        ValeurDeCase v5 = new ValeurDeCaseAsChar('5');
        assertNull(grille.getValeur(0, 0));
        assertTrue(grille.possible(0, 0, v5));
        grille.setValeur(0, 0, v5);
        assertEquals(v5, grille.getValeur(0, 0));
        grille.vider();
        assertNull(grille.getValeur(0, 0));
    }

    @Test
    @DisplayName("Coordonnées hors bornes")
    void testHorsBornes() {
        assertThrows(GrilleException.class, () -> grille.getValeur(-1, 0));
        assertThrows(GrilleException.class, () -> grille.getValeur(9, 0));
        assertThrows(GrilleException.class, () -> grille.setValeur(0, 9, new ValeurDeCaseAsChar('1')));
        assertThrows(GrilleException.class, () -> grille.possible(0, -1, new ValeurDeCaseAsChar('1')));
    }

    @Test
    @DisplayName("Valeur non autorisée")
    void testValeurNonAutorisee() {
        ValeurDeCase vX = new ValeurDeCaseAsChar('X');
        assertThrows(GrilleException.class, () -> grille.setValeur(0, 0, vX));
        assertThrows(GrilleException.class, () -> grille.possible(0, 0, vX));
    }

    @Test
    @DisplayName("Conflit de ligne")
    void testConflitLigne() throws Exception {
        ValeurDeCase v3 = new ValeurDeCaseAsChar('3');
        grille.setValeur(0, 0, v3);
        assertFalse(grille.possible(5, 0, v3));
        assertThrows(GrilleException.class, () -> grille.setValeur(5, 0, v3));
    }

    @Test
    @DisplayName("Conflit de colonne")
    void testConflitColonne() throws Exception {
        ValeurDeCase v7 = new ValeurDeCaseAsChar('7');
        grille.setValeur(2, 1, v7);
        assertFalse(grille.possible(2, 8, v7));
        assertThrows(GrilleException.class, () -> grille.setValeur(2, 8, v7));
    }

    @Test
    @DisplayName("Conflit de sous-grille 3x3")
    void testConflitSousGrille() throws Exception {
        ValeurDeCase v4 = new ValeurDeCaseAsChar('4');
        grille.setValeur(1, 1, v4); // dans bloc (0,0)
        assertFalse(grille.possible(2, 2, v4)); // même bloc
        assertThrows(GrilleException.class, () -> grille.setValeur(2, 2, v4));
    }

    @Test
    @DisplayName("Complete() faux au départ puis vrai après remplissage valide")
    void testComplete() throws Exception {
        assertFalse(grille.complete());

        // Remplit une solution valide (schéma latin standard respectant blocs)
        // valeur = ((y*3 + y/3 + x) % 9) + 1
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                int n = ((y * 3 + (y / 3) + x) % 9) + 1;
                ValeurDeCase v = new ValeurDeCaseAsChar((char) ('0' + n));
                assertTrue(grille.possible(x, y, v), "Placement invalide en (" + x + "," + y + ")");
                grille.setValeur(x, y, v);
            }
        }
        assertTrue(grille.complete());
    }
}
