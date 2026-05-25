package fr.esgi.tracker.util;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Classe utilitaire pour la gestion des samples externes.
 */
public class SampleUtil {

    private static final String SAMPLES_DIR_NAME = "TrackerSamples";

    /**
     * Retourne le chemin du dossier où les samples de l'utilisateur sont stockés.
     * Le dossier est créé s'il n'existe pas.
     * Le chemin est : C:\Users\VOTRE_NOM\Documents\TrackerSamples
     * @return Le chemin du dossier des samples.
     */
    public static Path getExternalSamplesPath() {
        // On récupère le dossier "Documents" de l'utilisateur de manière portable
        String userDocuments = System.getProperty("user.home") + File.separator + "Documents";
        Path samplesPath = Paths.get(userDocuments, SAMPLES_DIR_NAME);

        // On crée le dossier s'il n'existe pas
        File samplesDir = samplesPath.toFile();
        if (!samplesDir.exists()) {
            samplesDir.mkdirs();
        }
        return samplesPath;
    }
}