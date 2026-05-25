package fr.esgi.tracker.business;

import java.util.HashMap;
import java.util.Map;

/**
 * Représente une piste musicale.
 * Une piste est une séquence de 64 lignes, où chaque ligne peut contenir une note.
 */
public class Piste {

    // Constante pour définir la taille de notre piste, c'est une bonne pratique.
    public static final int NOMBRE_LIGNES = 64;

    // On utilise une Map pour stocker les notes.
    // La clé (Integer) est le numéro de la ligne (de 0 à 63).
    // La valeur (Note) est la note à jouer sur cette ligne.
    // L'avantage d'une Map, c'est qu'on ne stocke que les lignes qui ont une note.
    private Map<Integer, Note> notes;

    /**
     * Constructeur de la piste.
     * Il initialise la Map pour qu'elle soit prête à recevoir des notes.
     */
    public Piste() {
        this.notes = new HashMap<>();
    }

    /**
     * Ajoute ou remplace une note sur une ligne spécifique de la piste.
     * @param ligne Le numéro de la ligne (doit être entre 0 et 63).
     * @param note La note à placer sur la ligne.
     */
    public void addNote(int ligne, Note note) {
        // On vérifie que le numéro de ligne est valide avant d'ajouter la note.
        if (ligne >= 0 && ligne < NOMBRE_LIGNES) {
            this.notes.put(ligne, note);
        }
    }

    /**
     * Supprime la note d'une ligne spécifique.
     * @param ligne Le numéro de la ligne (de 0 à 63).
     */
    public void removeNote(int ligne) {
        if (ligne >= 0 && ligne < NOMBRE_LIGNES) {
            this.notes.remove(ligne);
        }
    }

    public Note getNote(int ligne) {
        return this.notes.get(ligne);
    }

    /**
     * Vide complètement la piste de toutes ses notes.
     */
    public void clear() {
        this.notes.clear();
    }

    /**
     * Retourne toutes les notes de la piste.
     * @return La Map contenant les notes.
     */
    public Map<Integer, Note> getNotes() {
        return notes;
    }
}