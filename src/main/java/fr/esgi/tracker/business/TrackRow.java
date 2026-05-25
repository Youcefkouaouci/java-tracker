package fr.esgi.tracker.business;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 * Classe de modèle pour l'affichage dans le TableView.
 * Elle représente une seule ligne de notre piste dans l'interface graphique.
 *
 * On utilise des "Properties" (SimpleIntegerProperty, SimpleStringProperty)
 * car c'est le mécanisme que JavaFX utilise pour mettre à jour automatiquement
 * l'interface quand les données changent.
 */
public class TrackRow {

    private final SimpleIntegerProperty lineNumber;
    private final SimpleStringProperty noteName;

    public TrackRow(int lineNumber, String noteName) {
        this.lineNumber = new SimpleIntegerProperty(lineNumber);
        this.noteName = new SimpleStringProperty(noteName);
    }

    // Getters pour les propriétés, nécessaires pour que le TableView puisse les lire.
    public int getLineNumber() {
        return lineNumber.get();
    }

    public SimpleIntegerProperty lineNumberProperty() {
        return lineNumber;
    }

    public String getNoteName() {
        return noteName.get();
    }

    public SimpleStringProperty noteNameProperty() {
        return noteName;
    }

    // Setter pour le nom de la note, qui nous permettra de le modifier plus tard.
    public void setNoteName(String noteName) {
        this.noteName.set(noteName);
    }
}