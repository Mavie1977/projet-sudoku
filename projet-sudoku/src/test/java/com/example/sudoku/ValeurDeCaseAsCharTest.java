package com.example.sudoku;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ValeurDeCaseAsCharTest {

    @Test
    @DisplayName("asChar, equals, hashCode, toString")
    void testBasics() {
        ValeurDeCaseAsChar v5a = new ValeurDeCaseAsChar('5');
        ValeurDeCaseAsChar v5b = new ValeurDeCaseAsChar('5');
        ValeurDeCaseAsChar v6 = new ValeurDeCaseAsChar('6');

        assertEquals('5', v5a.asChar());
        assertEquals(v5a, v5b);
        assertNotEquals(v5a, v6);
        assertEquals(v5a.hashCode(), v5b.hashCode());
        assertEquals("5", v5a.toString());
    }
}
