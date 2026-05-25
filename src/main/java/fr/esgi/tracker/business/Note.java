package fr.esgi.tracker.business;

/**
 * Représente une note de musique ou un sample à jouer.
 * C'est l'objet de base qui sera placé sur notre piste.
 * Pour l'instant, une note est simplement définie par son nom.
 */
public class Note {

    private String name;

    // Constructeur vide, utile pour certaines manipulations
    public Note() {
    }

    // Constructeur principal pour créer une note avec un nom
    public Note(String name) {
        this.name = name;
    }

    // Getter pour récupérer le nom de la note
    public String getName() {
        return name;
    }

    // Setter pour modifier le nom de la note
    public void setName(String name) {
        this.name = name;
    }

    // On redéfinit la méthode toString() pour avoir un affichage lisible,
    // par exemple quand on voudra débugger ou afficher la note dans la console.
    @Override
    public String toString() {
        return "Note{" +
                "name='" + name + '\'' +
                '}';
    }
}