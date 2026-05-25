package fr.esgi.tracker.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import fr.esgi.tracker.business.Piste;
import fr.esgi.tracker.service.IFileService;

import java.io.File;
import java.io.IOException;

/**
 * Implémentation du service de gestion de fichiers.
 * Utilise la bibliothèque Jackson pour sérialiser/désérialiser les objets Piste en JSON.
 */
public class FileServiceImpl implements IFileService {

    // ObjectMapper est l'objet principal de Jackson qui fait tout le travail.
    private final ObjectMapper objectMapper;

    public FileServiceImpl() {
        this.objectMapper = new ObjectMapper();
        // On configure l'ObjectMapper pour qu'il écrive un JSON "joli" et indenté.
        // C'est plus facile à lire pour un humain si on doit débugger le fichier.
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    @Override
    public void savePiste(Piste piste, File file) throws IOException {
        // C'est la ligne magique de Jackson pour la sauvegarde.
        objectMapper.writeValue(file, piste);
    }

    @Override
    public Piste loadPiste(File file) throws IOException {
        // Et voici la ligne magique pour le chargement.
        // On lui donne le fichier et la classe de l'objet qu'on veut reconstruire.
        return objectMapper.readValue(file, Piste.class);
    }
}