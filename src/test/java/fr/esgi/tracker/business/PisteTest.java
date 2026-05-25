package fr.esgi.tracker.business;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe Piste.
 */
class PisteTest {

    private Piste piste;

    @BeforeEach
    void setUp() {
        piste = new Piste();
    }

    @Test
    void testAddAndGetNote() {
        Note note = new Note("C2.wav");
        int ligne = 5;

        piste.addNote(ligne, note);

        Note noteRecuperee = piste.getNote(ligne);
        assertNotNull(noteRecuperee);
        assertEquals("C2.wav", noteRecuperee.getName());
    }

    @Test
    void testAddNoteOnInvalidLine() {
        Note note = new Note("F2.wav");
        int ligneInvalide = 100;

        piste.addNote(ligneInvalide, note);

        Note noteRecuperee = piste.getNote(ligneInvalide);
        assertNull(noteRecuperee);
    }
}