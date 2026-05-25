package fr.esgi.tracker.service.impl;

import fr.esgi.tracker.business.Note;
import fr.esgi.tracker.business.Piste;
import fr.esgi.tracker.service.IFileService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de test pour FileServiceImpl.
 */
class FileServiceImplTest {

    private IFileService fileService;

    @TempDir
    File tempDir;

    @BeforeEach
    void setUp() {
        fileService = new FileServiceImpl();
    }

    @Test
    void testSaveAndLoadPiste() throws IOException {
        Piste pisteOriginale = new Piste();
        pisteOriginale.addNote(10, new Note("E3.wav"));
        File testFile = new File(tempDir, "test-piste.trk");

        fileService.savePiste(pisteOriginale, testFile);
        Piste pisteChargee = fileService.loadPiste(testFile);

        assertNotNull(pisteChargee);
        Note noteChargee = pisteChargee.getNote(10);
        assertNotNull(noteChargee);
        assertEquals("E3.wav", noteChargee.getName());
        assertNull(pisteChargee.getNote(11));
    }

    @Test
    void testLoadNonExistentFile() {
        File nonExistentFile = new File(tempDir, "fichier-inexistant.trk");

        // ACT & ASSERT
        // On vérifie que l'action lève bien l'exception attendue.
        assertThrows(IOException.class, () -> {
            fileService.loadPiste(nonExistentFile);
        });
    }
}