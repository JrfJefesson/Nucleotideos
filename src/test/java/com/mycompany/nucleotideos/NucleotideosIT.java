/**
 * @author Jéfersonramosfonseca
 * @author Matheusjorge
 */

/*
    Classe para testes do programa Nucleotideos
*/

package com.mycompany.nucleotideos;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class NucleotideosIT {
    
    @BeforeEach
    void inicializar() {
        System.out.println("Início do teste");
    }

    @AfterEach
    void finalizar() {
        System.out.println("Fim do teste");
    }

    @Test
    @DisplayName("Contagem correta para DNA totalmente válido: ACTGACTG")
    void testDnaValido() {
        String dna = "ACTGACTG";
        int[] esperado = {2, 2, 2, 2, 0};
        System.out.println("@Test contagem correta para DNA: " + dna);
        assertArrayEquals(esperado, Nucleotideos.calculoDeNucleotideos(dna));
    }

    @Test
    @DisplayName("Retorna null se DNA tiver mais de 10% de erros: ACACTGTGCXZ")
    void testDnaComErros() {
        String dna = "ACACTGTGCXZ";
        System.out.println("@Test retorna null se o DNA: " + dna + " tiver mais de 10% de erros");
        assertNull(Nucleotideos.calculoDeNucleotideos(dna));
    }

    @Test
    @DisplayName("Exceção ao passar sequência vazia")
    void testSequenciaVazia() {
        Exception erro = assertThrows(IllegalArgumentException.class, () -> {
            Nucleotideos.calculoDeNucleotideos("");
            System.out.println("@Test para DNA vazio ");
        });
        assertEquals("A sequência não pode ser vazia.", erro.getMessage());
    }

    @Test
    @DisplayName("DNA com 1 erro (abaixo de 10%) ainda retorna array")
    void testDnaComErroPequeno() {
        String dna = "AACTGTCGBA";
        int[] esperado = {3, 2, 2, 2, 1};
        System.out.println("@Test com erros abaixo de 10%: " + dna);
        assertArrayEquals(esperado, Nucleotideos.calculoDeNucleotideos(dna));
    }
    
}
