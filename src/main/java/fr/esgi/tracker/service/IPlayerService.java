package fr.esgi.tracker.service;

import fr.esgi.tracker.business.Note;

/**
 * Interface pour le service de lecture audio.
 * Elle définit le contrat des fonctionnalités que notre lecteur doit offrir.
 */
public interface IPlayerService {

    /**
     * Joue une note spécifique.
     * @param note La note à jouer.
     */
    void play(Note note);

    /**
     * Arrête la lecture en cours.
     */
    void stop();

}