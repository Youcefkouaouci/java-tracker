package fr.esgi.tracker.controller;

import fr.esgi.tracker.business.Note;
import fr.esgi.tracker.business.Piste;
import fr.esgi.tracker.business.TrackRow;
import fr.esgi.tracker.service.IFileService;
import fr.esgi.tracker.service.IPlayerService;
import fr.esgi.tracker.service.impl.FileServiceImpl;
import fr.esgi.tracker.service.impl.PlayerServiceImpl;
import fr.esgi.tracker.util.SampleUtil;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * Contrôleur principal de l'application (main.fxml).
 * Gère les interactions entre la vue et les services.
 */
public class MainController {

    // Composants FXML
    @FXML private TableView<TrackRow> trackTableView;
    @FXML private TableColumn<TrackRow, Number> lineColumn;
    @FXML private TableColumn<TrackRow, String> noteColumn;
    @FXML private Slider tempoSlider;
    @FXML private Label tempoLabel;

    // Services et Modèle
    private final IPlayerService playerService = new PlayerServiceImpl();
    private final IFileService fileService = new FileServiceImpl();
    private Piste piste = new Piste();

    // Données pour la TableView
    private final ObservableList<TrackRow> trackData = FXCollections.observableArrayList();

    // Moteur de lecture
    private Timeline timeline;
    private int currentLine = 0;

    /**
     * Méthode d'initialisation appelée par JavaFX après le chargement du FXML.
     */
    @FXML
    private void initialize() {
        // Initialisation de la grille
        for (int i = 0; i < Piste.NOMBRE_LIGNES; i++) {
            trackData.add(new TrackRow(i + 1, ""));
        }
        lineColumn.setCellValueFactory(cellData -> cellData.getValue().lineNumberProperty());
        noteColumn.setCellValueFactory(cellData -> cellData.getValue().noteNameProperty());
        trackTableView.setItems(trackData);

        // Liaison du slider de tempo au label
        tempoSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            tempoLabel.setText(String.format("%.0f", newVal));
        });
    }

    /**
     * Gère l'action "Sauvegarder Piste".
     */
    @FXML
    private void onSave() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Sauvegarder la piste");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Fichiers Tracker (*.trk)", "*.trk"));
        Stage stage = (Stage) trackTableView.getScene().getWindow();
        File file = fileChooser.showSaveDialog(stage);
        if (file != null) {
            try {
                fileService.savePiste(piste, file);
            } catch (IOException e) {
                System.err.println("Erreur lors de la sauvegarde du fichier : " + e.getMessage());
            }
        }
    }

    /**
     * Gère l'action "Charger Piste".
     */
    @FXML
    private void onLoad() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Charger une piste");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Fichiers Tracker (*.trk)", "*.trk"));
        Stage stage = (Stage) trackTableView.getScene().getWindow();
        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            try {
                this.piste = fileService.loadPiste(file);
                updateTrackView();
            } catch (IOException e) {
                System.err.println("Erreur lors du chargement du fichier : " + e.getMessage());
            }
        }
    }
    
    /**
     * Gère l'action "Charger un Sample".
     */
    @FXML
    private void onLoadSample() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Charger un sample");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Fichiers Audio (*.wav)", "*.wav"));
        Stage stage = (Stage) trackTableView.getScene().getWindow();
        File selectedFile = fileChooser.showOpenDialog(stage);

        if (selectedFile != null) {
            try {
                Path destinationDir = SampleUtil.getExternalSamplesPath();
                Path destinationFile = destinationDir.resolve(selectedFile.getName());
                Files.copy(selectedFile.toPath(), destinationFile, StandardCopyOption.REPLACE_EXISTING);
                playerService.play(new Note(selectedFile.getName()));
            } catch (IOException e) {
                System.err.println("Erreur lors du chargement du sample : " + e.getMessage());
            }
        }
    }

    /**
     * Gère l'action "À propos".
     */
    @FXML
    private void onAbout() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/view/about.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage aboutStage = new Stage();
            aboutStage.setTitle("À propos de Tracker ESGI");
            aboutStage.setScene(scene);
            aboutStage.initModality(Modality.APPLICATION_MODAL);
            aboutStage.showAndWait();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'ouverture de la fenêtre 'À propos' : " + e.getMessage());
        }
    }

    /**
     * Met à jour la TableView avec les données de l'objet Piste.
     */
    private void updateTrackView() {
        for (int i = 0; i < Piste.NOMBRE_LIGNES; i++) {
            Note note = piste.getNote(i);
            TrackRow row = trackData.get(i);
            row.setNoteName(note != null ? note.getName() : "");
        }
    }

    /**
     * Gère l'action "Play".
     */
    @FXML
    private void onPlayButtonPressed() {
        if (timeline != null) {
            timeline.stop();
        }
        currentLine = 0;
        
        double bpm = tempoSlider.getValue();
        double durationInMillis = (60.0 / bpm) / 4.0 * 1000.0;

        timeline = new Timeline(new KeyFrame(Duration.millis(durationInMillis), event -> {
            if (currentLine >= Piste.NOMBRE_LIGNES) {
                timeline.stop();
                return;
            }
            trackTableView.getSelectionModel().select(currentLine);
            trackTableView.scrollTo(currentLine);
            Note noteToPlay = piste.getNote(currentLine);
            if (noteToPlay != null) {
                playerService.play(noteToPlay);
            }
            currentLine++;
        }));
        timeline.setCycleCount(Piste.NOMBRE_LIGNES + 1);
        timeline.play();
    }

    /**
     * Gère l'action "Stop".
     */
    @FXML
    private void onStopButtonPressed() {
        if (timeline != null) {
            timeline.stop();
        }
    }

    /**
     * Gère l'action "Clear".
     */
    @FXML
    private void onClearButtonPressed() {
        piste.clear();
        updateTrackView();
    }

    /**
     * Gère les entrées clavier pour jouer et enregistrer des notes.
     * @param event L'événement clavier.
     */
    public void handleKeyPress(KeyEvent event) {
        String noteToPlay = null;
        KeyCode code = event.getCode();

        if (code == KeyCode.DELETE) {
            TrackRow selectedRow = trackTableView.getSelectionModel().getSelectedItem();
            if (selectedRow != null) {
                int lineIndex = selectedRow.getLineNumber() - 1;
                piste.removeNote(lineIndex);
                selectedRow.setNoteName("");
            }
            return;
        }

        switch (code) {
            // Mapping clavier AZERTY pour 2 octaves
            case Q: noteToPlay = "C2.wav"; break;
            case S: noteToPlay = "D2.wav"; break;
            case D: noteToPlay = "E2.wav"; break;
            case F: noteToPlay = "F2.wav"; break;
            case G: noteToPlay = "G2.wav"; break;
            case H: noteToPlay = "A2.wav"; break;
            case J: noteToPlay = "B2.wav"; break;
            case Z: noteToPlay = "CS2.wav"; break;
            case E: noteToPlay = "DS2.wav"; break;
            case T: noteToPlay = "FS2.wav"; break;
            case Y: noteToPlay = "GS2.wav"; break;
            case U: noteToPlay = "AS2.wav"; break;
            case A: noteToPlay = "C3.wav"; break;
            case W: noteToPlay = "D3.wav"; break;
            case C: noteToPlay = "E3.wav"; break;
            case V: noteToPlay = "F3.wav"; break;
            case B: noteToPlay = "G3.wav"; break;
            case N: noteToPlay = "A3.wav"; break;
            case COMMA: noteToPlay = "B3.wav"; break;
            case DIGIT2: noteToPlay = "CS3.wav"; break;
            case DIGIT3: noteToPlay = "DS3.wav"; break;
            case DIGIT5: noteToPlay = "FS3.wav"; break;
            case DIGIT6: noteToPlay = "GS3.wav"; break;
            case DIGIT7: noteToPlay = "AS3.wav"; break;
        }

        if (noteToPlay != null) {
            playAndRecordNote(noteToPlay);
        }
    }

    /**
     * Gère le clic sur les touches du piano.
     * @param event L'événement de clic.
     */
    @FXML
    private void onPianoKeyPressed(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();
        String buttonId = clickedButton.getId();
        String noteToPlay = null;

        switch (buttonId) {
            case "keyC2": noteToPlay = "C2.wav"; break;
            case "keyCS2": noteToPlay = "CS2.wav"; break;
            case "keyD2": noteToPlay = "D2.wav"; break;
            case "keyDS2": noteToPlay = "DS2.wav"; break;
            case "keyE2": noteToPlay = "E2.wav"; break;
            case "keyF2": noteToPlay = "F2.wav"; break;
            case "keyFS2": noteToPlay = "FS2.wav"; break;
            case "keyG2": noteToPlay = "G2.wav"; break;
            case "keyGS2": noteToPlay = "GS2.wav"; break;
            case "keyA2": noteToPlay = "A2.wav"; break;
            case "keyAS2": noteToPlay = "AS2.wav"; break;
            case "keyB2": noteToPlay = "B2.wav"; break;
            case "keyC3": noteToPlay = "C3.wav"; break;
            case "keyCS3": noteToPlay = "CS3.wav"; break;
            case "keyD3": noteToPlay = "D3.wav"; break;
            case "keyDS3": noteToPlay = "DS3.wav"; break;
            case "keyE3": noteToPlay = "E3.wav"; break;
            case "keyF3": noteToPlay = "F3.wav"; break;
            case "keyFS3": noteToPlay = "FS3.wav"; break;
            case "keyG3": noteToPlay = "G3.wav"; break;
            case "keyGS3": noteToPlay = "GS3.wav"; break;
            case "keyA3": noteToPlay = "A3.wav"; break;
            case "keyAS3": noteToPlay = "AS3.wav"; break;
            case "keyB3": noteToPlay = "B3.wav"; break;
        }

        if (noteToPlay != null) {
            playAndRecordNote(noteToPlay);
        }
    }

    /**
     * Factorisation de la logique pour jouer et enregistrer une note.
     * @param noteName Le nom du fichier son.
     */
    private void playAndRecordNote(String noteName) {
        playerService.play(new Note(noteName));
        TrackRow selectedRow = trackTableView.getSelectionModel().getSelectedItem();
        if (selectedRow != null) {
            selectedRow.setNoteName(noteName);
            int lineIndex = selectedRow.getLineNumber() - 1;
            piste.addNote(lineIndex, new Note(noteName));
        }
    }
}