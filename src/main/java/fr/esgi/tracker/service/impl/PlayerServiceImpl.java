package fr.esgi.tracker.service.impl;

import fr.esgi.tracker.business.Note;
import fr.esgi.tracker.service.IPlayerService;
import fr.esgi.tracker.util.SampleUtil;
import javafx.scene.media.AudioClip;

import java.io.File;
import java.net.URL;
import java.nio.file.Path;

/**
 * Implémentation du service de lecture audio.
 */
public class PlayerServiceImpl implements IPlayerService {

    @Override
    public void play(Note note) {
        if (note == null || note.getName() == null || note.getName().isEmpty()) {
            return;
        }

        try {
            URL resourceUrl = findSampleUrl(note.getName());

            if (resourceUrl == null) {
                System.err.println("Fichier son introuvable : " + note.getName());
                return;
            }

            final AudioClip audioClip = createAudioClip(resourceUrl.toExternalForm());
            audioClip.play();

        } catch (Exception e) {
            System.err.println("Erreur lors de la lecture du son : " + e.getMessage());
        }
    }

    /**
     * Cherche un sample dans les ressources internes, puis dans le dossier externe.
     * @param sampleName Nom du fichier son.
     * @return URL de la ressource, ou null si introuvable.
     */
    private URL findSampleUrl(String sampleName) {
        // 1. Recherche interne
        URL internalUrl = getClass().getResource("/samples/" + sampleName);
        if (internalUrl != null) {
            return internalUrl;
        }

        // 2. Recherche externe
        try {
            Path externalPath = SampleUtil.getExternalSamplesPath().resolve(sampleName);
            File externalFile = externalPath.toFile();
            if (externalFile.exists()) {
                return externalPath.toUri().toURL();
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche du sample externe : " + e.getMessage());
        }

        return null;
    }

    /**
     * Crée une instance d'AudioClip.
     * Séparée pour permettre le mock dans les tests.
     * @param url URL du fichier son.
     * @return Nouvelle instance d'AudioClip.
     */
    protected AudioClip createAudioClip(String url) {
        return new AudioClip(url);
    }

    @Override
    public void stop() {
        // Non implémenté pour AudioClip
    }
}