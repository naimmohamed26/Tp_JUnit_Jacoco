package com.example.tp;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("StringTools - tests de bornes et logique")
class StringToolsTest {

    private final StringTools tools = new StringTools();

    @Test
    void safeSlice_null_throws() {
        assertThrows(IllegalArgumentException.class, () -> tools.safeSlice(null, 0, 1));
    }

    @Test
    void safeSlice_bounds() {
        assertEquals("", tools.safeSlice("ijk", 2, 2));
        assertEquals("jk", tools.safeSlice("ijk", 1, 5)); // end tronqué
        assertEquals("ij", tools.safeSlice("ijk", -10, 2)); // start corrigé
        assertEquals("", tools.safeSlice("ijk", 3, 0)); // start>=end
    }

    @Test
    void palindrome_basic() {
        assertTrue(tools.isLoosePalindrome("radar"));
        assertTrue(tools.isLoosePalindrome("r e s s a s s e r"));
        assertFalse(tools.isLoosePalindrome("ijk"));
        assertFalse(tools.isLoosePalindrome(null));
    }
}
