/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.yourproject;

/**
 *
 * @author Younes
 */
import java.util.Scanner;
public class NotesGrups {

    public static double mitjanaGrup(double[][] notes, int grup) {
        if (!esGrupValid(notes, grup)) return 0.0;

        int index = grup - 1;
        double[] fila = notes[index];

        double suma = 0;
        for (double nota : fila) {
            suma += nota;
        }

        if (fila.length == 0) return 0.0;

        return suma / fila.length;
    }

    public static double notaMax(double[][] notes, int grup) {
        if (!esGrupValid(notes, grup)) return 0.0;

        int index = grup - 1;
        double[] fila = notes[index];

        double max = 0.0;
        for (double nota : fila) {
            if (nota > max) {
                max = nota;
            }
        }
        return max;
    }

    public static int aprovatsGrup(double[][] notes, int grup) {
        if (!esGrupValid(notes, grup)) return 0;

        int index = grup - 1;
        double[] fila = notes[index];

        int comptador = 0;
        for (double nota : fila) {
            if (nota >= 5.0) {
                comptador++;
            }
        }
        return comptador;
    }

    public static int aprovatsTotals(double[][] notes) {
        if (notes == null) return 0;

        int totalAprovats = 0;

        for (double[] fila : notes) {
            if (fila != null && fila.length > 0) {
                for (double nota : fila) {
                    if (nota >= 5.0) {
                        totalAprovats++;
                    }
                }
            }
        }
        return totalAprovats;
    }

    private static boolean esGrupValid(double[][] notes, int grup) {
        if (grup < 1 || grup > 3) return false;
        if (notes == null) return false;

        int index = grup - 1;

        if (index >= notes.length) return false;

        double[] fila = notes[index];
        if (fila == null || fila.length == 0) return false;

        return true;
    }

    public static void main(String[] args) {
        double[][] notes = new double[3][15];
        
        notes[0][0] = 10.0; 
        
        Scanner sc = new Scanner(System.in);
        boolean sortir = false;

        while (!sortir) {
            System.out.println("\n--- MENU DE GESTIO DE NOTES ---");
            System.out.println("1. Assignar notes");
            System.out.println("2. Mostrar mitjana d'un grup");
            System.out.println("3. Mostrar nota maxima d'un grup");
            System.out.println("4. Aprovats per grup");
            System.out.println("5. Aprovats totals");
            System.out.println("0. Sortir");
            System.out.print("Escull una opcio: ");

            int opcio = sc.nextInt();

            if (opcio == 0) {
                sortir = true;
            } else if (opcio == 2) {
                System.out.print("Introdueix el grup (1-3): ");
                int g = sc.nextInt();
                System.out.println("Mitjana: " + mitjanaGrup(notes, g));
            } else if (opcio == 3) {
                System.out.print("Introdueix el grup (1-3): ");
                int g = sc.nextInt();
                System.out.println("Nota Maxima: " + notaMax(notes, g));
            } else if (opcio == 4) {
                System.out.print("Introdueix el grup (1-3): ");
                int g = sc.nextInt();
                System.out.println("Aprovats al grup " + g + ": " + aprovatsGrup(notes, g));
            } else if (opcio == 5) {
                System.out.println("Aprovats totals: " + aprovatsTotals(notes));
            } else {
                System.out.println("Opcio no implementada en aquest exemple o incorrecta.");
            }
        }
        sc.close();
    }
}