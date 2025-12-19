package org.yourcompany.yourproject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class TestNotesGrups {

    // TESTS MITJANA GRUP
    @Test
    public void testMitjanaGrupAmbNotesPositives() {
        double[][] notes = new double[3][15];
        for (int i = 0; i < 15; i++) {
            notes[0][i] = 7.0;
        }
        double resultat = NotesGrups.mitjanaGrup(notes, 1);
        assertEquals(7.0, resultat, 0.01);
    }

    @Test
    public void testMitjanaGrupAmbNotesDiferents() {
        double[][] notes = new double[3][15];
        notes[1][0] = 10.0;
        notes[1][1] = 5.0;
        notes[1][2] = 8.0;
        for (int i = 3; i < 15; i++) {
            notes[1][i] = 6.0;
        }
        double suma = 10.0 + 5.0 + 8.0 + (6.0 * 12);
        double esperada = suma / 15;
        double resultat = NotesGrups.mitjanaGrup(notes, 2);
        assertEquals(esperada, resultat, 0.01);
    }

    @Test
    public void testMitjanaGrupAmbZeros() {
        double[][] notes = new double[3][15];
        for (int i = 0; i < 15; i++) {
            notes[2][i] = 0.0;
        }
        double resultat = NotesGrups.mitjanaGrup(notes, 3);
        assertEquals(0.0, resultat, 0.01);
    }

    @Test
    void testMitjanaGrupAmbGrupIncorrecte() {
        double[][] notes = new double[3][15];
        assertEquals(0.0, NotesGrups.mitjanaGrup(notes, 10000));
    }

    @Test
    void testMitjanaGrupAmbTotNotesBuides() {
        double[][] notes = {};
        assertEquals(0.0, NotesGrups.mitjanaGrup(notes, 1));
    }

    @Test
    void testMitjanaGrupAmbGrupNotesBuides() {
        double[][] notes = {{},{},{}};
        assertEquals(0.0, NotesGrups.mitjanaGrup(notes, 1));
    }

    @Test
    void testMitjanaGrupAmbNull() {
        double[][] notes = null;
        double resultat = NotesGrups.mitjanaGrup(notes, 1);
        assertEquals(0.0, resultat, 0.01);
    }

    @Test
    void testMitjanaGrupAmbFilaNull() {
        double[][] notes = new double[3][];
        notes[0] = null;
        double resultat = NotesGrups.mitjanaGrup(notes, 1);
        assertEquals(0.0, resultat, 0.01);
    }

    // TESTS NOTA MÀXIMA
    @Test
    public void testNotaMaxAmbUnaNotaMaxima() {
        double[][] notes = new double[3][15];
        notes[0][0] = 5.0;
        notes[0][1] = 8.0;
        notes[0][2] = 10.0;
        notes[0][3] = 7.0;
        for (int i = 4; i < 15; i++) {
            notes[0][i] = 6.0;
        }
        double resultat = NotesGrups.notaMax(notes, 1);
        assertEquals(10.0, resultat, 0.01);
    }

    @Test
    public void testNotaMaxAmbTotesIguals() {
        double[][] notes = new double[3][15];
        for (int i = 0; i < 15; i++) {
            notes[1][i] = 7.5;
        }
        double resultat = NotesGrups.notaMax(notes, 2);
        assertEquals(7.5, resultat, 0.01);
    }

    @Test
    public void testNotaMaxAmbZeros() {
        double[][] notes = new double[3][15];
        for (int i = 0; i < 15; i++) {
            notes[2][i] = 0.0;
        }
        double resultat = NotesGrups.notaMax(notes, 3);
        assertEquals(0.0, resultat, 0.01);
    }

    @Test
    public void testNotaMaxAmbNotaAlFinal() {
        double[][] notes = new double[3][15];
        for (int i = 0; i < 14; i++) {
            notes[0][i] = 5.0;
        }
        notes[0][14] = 9.5;
        double resultat = NotesGrups.notaMax(notes, 1);
        assertEquals(9.5, resultat, 0.01);
    }

    @Test
    void testNotaMaximaAmbTotNotesBuides() {
        double[][] notes = {};
        assertEquals(0.0, NotesGrups.notaMax(notes, 1));
    }

    @Test
    void testNotaMaximaAmbGrupNotesBuides() {
        double[][] notes = {{},{},{}};
        assertEquals(0.0, NotesGrups.notaMax(notes, 1));
    }

    @Test
    void testNotaMaxAmbGrupIncorrecte() {
        double[][] notes = new double[3][15];
        double resultat = NotesGrups.notaMax(notes, 99);
        assertEquals(0.0, resultat, 0.01);
    }

    @Test
    void testNotaMaxAmbNull() {
        double[][] notes = null;
        double resultat = NotesGrups.notaMax(notes, 1);
        assertEquals(0.0, resultat, 0.01);
    }


    // TESTS APROVATS GRUP
    @Test
    public void testAprovatsGrupAmbTotsAprovats() {
        double[][] notes = new double[3][15];
        for (int i = 0; i < 15; i++) {
            notes[0][i] = 7.0;
        }
        int resultat = NotesGrups.aprovatsGrup(notes, 1);
        assertEquals(15, resultat);
    }

    @Test
    public void testAprovatsGrupAmbTotsSuspesos() {
        double[][] notes = new double[3][15];
        for (int i = 0; i < 15; i++) {
            notes[1][i] = 3.0;
        }
        int resultat = NotesGrups.aprovatsGrup(notes, 2);
        assertEquals(0, resultat);
    }

    @Test
    public void testAprovatsGrupAmbMescla() {
        double[][] notes = new double[3][15];
        notes[2][0] = 5.0;
        notes[2][1] = 6.0;
        notes[2][2] = 7.0;
        notes[2][3] = 4.5;
        notes[2][4] = 3.0;
        notes[2][5] = 8.0;
        notes[2][6] = 9.0;
        notes[2][7] = 2.0;
        notes[2][8] = 5.5;
        notes[2][9] = 4.0;
        notes[2][10] = 6.5;
        notes[2][11] = 7.5;
        notes[2][12] = 3.5;
        notes[2][13] = 8.5;
        notes[2][14] = 9.5;
        int resultat = NotesGrups.aprovatsGrup(notes, 3);
        assertEquals(10, resultat);
    }

    @Test
    public void testAprovatsGrupAmbCinc() {
        double[][] notes = new double[3][15];
        for (int i = 0; i < 15; i++) {
            notes[0][i] = 5.0;
        }
        int resultat = NotesGrups.aprovatsGrup(notes, 1);
        assertEquals(15, resultat);
    }

    @Test
    public void testAprovatsGrupAmbNotesLimitrofes() {
        double[][] notes = new double[3][15];
        notes[1][0] = 4.9;
        notes[1][1] = 5.0;
        notes[1][2] = 5.1;
        for (int i = 3; i < 15; i++) {
            notes[1][i] = 4.0;
        }
        int resultat = NotesGrups.aprovatsGrup(notes, 2);
        assertEquals(2, resultat);
    }

    @Test
    void testAprovatsGrupAmbGrupIncorrecte() {
        double[][] notes = new double[3][15];
        int resultat = NotesGrups.aprovatsGrup(notes, -5);
        assertEquals(0, resultat);
    }


    // TESTS APROVATS TOTALS
    @Test
    public void testAprovatsTotalsAmbTotsAprovats() {
        double[][] notes = new double[3][15];
        for (int g = 0; g < 3; g++) {
            for (int i = 0; i < 15; i++) {
                notes[g][i] = 7.0;
            }
        }
        int resultat = NotesGrups.aprovatsTotals(notes);
        assertEquals(45, resultat);
    }

    @Test
    public void testAprovatsTotalsAmbTotsSuspesos() {
        double[][] notes = new double[3][15];
        for (int g = 0; g < 3; g++) {
            for (int i = 0; i < 15; i++) {
                notes[g][i] = 3.0;
            }
        }
        int resultat = NotesGrups.aprovatsTotals(notes);
        assertEquals(0, resultat);
    }

    @Test
    public void testAprovatsTotalsAmbMescla() {
        double[][] notes = new double[3][15];

        for (int i = 0; i < 5; i++) notes[0][i] = 5.0;
        for (int i = 5; i < 15; i++) notes[0][i] = 3.0;

        for (int i = 0; i < 10; i++) notes[1][i] = 6.0;
        for (int i = 10; i < 15; i++) notes[1][i] = 2.0;

        for (int i = 0; i < 15; i++) notes[2][i] = 4.0;

        int resultat = NotesGrups.aprovatsTotals(notes);
        assertEquals(15, resultat);
    }

    @Test
    void testAprovatsTotalsAmbTotNotesBuides() {
        double[][] notes = {};
        int resultat = NotesGrups.aprovatsTotals(notes);
        assertEquals(0, resultat);
    }

    @Test
    void testAprovatsTotalsAmbGrupsBuits() {
        double[][] notes = {{},{},{}};
        int resultat = NotesGrups.aprovatsTotals(notes);
        assertEquals(0, resultat);
    }

    @Test
    void testAprovatsTotalsAmbNull() {
        double[][] notes = null;
        int resultat = NotesGrups.aprovatsTotals(notes);
        assertEquals(0, resultat);
    }
}