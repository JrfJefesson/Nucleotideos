/**
 * @author Jéfersonramosfonseca
 * @author Matheusjorge
 */

/*
    Este programa faz a conversão de uma sequência de DNA em números
*/

package com.mycompany.nucleotideos;

public class Nucleotideos {

    public static int[] calculoDeNucleotideos(String dna) {

        // Validação para sequência nula ou vazia
        if (dna == null || dna.isEmpty()) {
            throw new IllegalArgumentException("A sequência não pode ser vazia.");
        }

        int a = 0;
        int c = 0;
        int g = 0;
        int t = 0;
        int erros = 0;

        for (int i = 0; i < dna.length(); i++) {
            switch (dna.charAt(i)) {
                case 'A' -> a++;
                case 'C' -> c++;
                case 'G' -> g++;
                case 'T' -> t++;
                default -> erros++;
            }
        }

        int[] sequencia = {a, c, g, t, erros};

        if (erros > 0) {
            if ((double) erros / dna.length() <= 0.1) {
                return sequencia;
            } else {
                return null;
            }
        } else {
            return sequencia;
        }
    }

    public static void main(String[] args) {
        String dna = "ACGTACGTAACGTACGTA3ACGTACGTAACGTACGTA";
        int numeros[] = calculoDeNucleotideos(dna);

        if (numeros == null) {
            System.out.println("A sequência de DNA é inválida!");
        } else {
            System.out.println("Resultados da contagem de nucleotídeos:");
            System.out.println("A: " + numeros[0]);
            System.out.println("C: " + numeros[1]);
            System.out.println("G: " + numeros[2]);
            System.out.println("T: " + numeros[3]);
            System.out.println("Erros: " + numeros[4]);
        }
    }
}
