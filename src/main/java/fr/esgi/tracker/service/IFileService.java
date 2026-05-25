package fr.esgi.tracker.service;

import fr.esgi.tracker.business.Piste;

import java.io.File;
import java.io.IOException;

/**
 * Interface pour le service de gestion de fichiers.
 * Définit le contrat pour la sauvegarde et le chargement des pistes.
 */
public interface IFileService {

    /**
     * Sauvegarde un objet Piste dans un fichier spécifié.
     * @param piste L'objet Piste à sauvegarder.
     * @param file Le fichier de destination.
     * @throws IOException Si une erreur survient lors de l'écriture du fichier.
     */
    void savePiste(Piste piste, File file) throws IOException;

    /**
     * Charge un objet Piste depuis un fichier spécifié.
     * @param file Le fichier à lire.
     * @return L'objet Piste chargé depuis le fichier.
     * @throws IOException Si une erreur survient lors de la lecture du fichier.
     */
    Piste loadPiste(File file) throws IOException;

}