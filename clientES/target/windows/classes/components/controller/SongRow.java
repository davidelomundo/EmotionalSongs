package emotionalsongs.resources.components.controller;

import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.StringJoiner;

import emotionalsongs.model.*;
import emotionalsongs.remote.RemoteCanzone;
import emotionalsongs.remote.RemoteValutazione;
import emotionalsongs.util.RemoteManager;

/**
 * Classe per la gestione della riga di una canzone.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class SongRow implements Initializable {
    private BorderPane borderPane;

    @FXML
    private GridPane gridPane;

    @FXML
    private Label lbNumero, lbNome, lbAutore, lbData, lbDurata, lbEmozione;

    @FXML
    private MenuButton mbPlaylist;

    private RemoteCanzone remoteCanzone = RemoteManager.getInstance().getRemoteCanzone();
    private RemoteValutazione remoteValutazione = RemoteManager.getInstance().getRemoteValutazione();

    private Canzone canzone;
    private int numeroCanzone;
    private ArrayList<Autore> autori;
    private Utente utente;
    private ArrayList<Playlist> playlists;
    private Color initialBackgroundColor;

    /**
     * Costruttore della classe SongRow.
     * 
     * @param utente     utente che sta visualizzando la pagina.
     * @param numero     numero della canzone.
     * @param canzone    canzone da visualizzare.
     * @param playlists  playlist dell'utente.
     * @param borderPane BorderPane principale dell'applicazione.
     */
    public SongRow(Utente utente, int numero, Canzone canzone, ArrayList<Playlist> playlists, BorderPane borderPane) {
        this.utente = utente;
        this.numeroCanzone = numero;
        this.canzone = canzone;
        this.playlists = playlists;
        this.borderPane = borderPane;
    }

    /**
     * Metodo chiamato dopo che l'elemento radice FXML è stato processato.
     * Inizializza i campi della riga della canzone.
     * 
     * @param location  L'URL utilizzato per risolvere i percorsi relativi
     *                  dell'oggetto root o null se l'oggetto root non è stato
     *                  risolto.
     * @param resources Il ResourceBundle che viene utilizzato per localizzare
     *                  gli oggetti root, o null se l'oggetto root non è stato
     *                  localizzato.
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {
            int[] emozioni = remoteValutazione.getContEmozioni(canzone.getID());
            // Inserisco max in lbEmozione
            boolean isEmpty = true;
            for (int i = 0; i < emozioni.length; i++) {
                if (emozioni[i] != 0) {
                    isEmpty = false;
                    break;
                }
            }
            if (isEmpty) {
                lbEmozione.setText("Nessuna emozione");
            } else {

                int max = 0;
                for (int i = 0; i < emozioni.length; i++) {
                    if (emozioni[i] > emozioni[max])
                        max = i;
                }

                switch (max) {
                    case 0:
                        lbEmozione.setText("Amazement");
                        break;
                    case 1:
                        lbEmozione.setText("Solemnity");
                        break;
                    case 2:
                        lbEmozione.setText("Tenderness");
                        break;
                    case 3:
                        lbEmozione.setText("Nostalgia");
                        break;
                    case 4:
                        lbEmozione.setText("Calmness");
                        break;
                    case 5:
                        lbEmozione.setText("Power");
                        break;
                    case 6:
                        lbEmozione.setText("Joy");
                        break;
                    case 7:
                        lbEmozione.setText("Tension");
                        break;
                    case 8:
                        lbEmozione.setText("Sadness");
                        break;
                }
            }

        } catch (

        RemoteException e) {
            e.printStackTrace();
        }

        if (numeroCanzone % 2 == 0)
            initialBackgroundColor = Color.rgb(255, 255, 255, 0.4);
        else
            initialBackgroundColor = Color.rgb(128, 128, 128, 0.4);
        gridPane.setBackground(new Background(new BackgroundFill(initialBackgroundColor, null, null)));

        try {
            autori = remoteCanzone.getAutori(canzone.getID());
        } catch (RemoteException e) {
            e.printStackTrace();
        }

        lbNumero.setText(Integer.toString(numeroCanzone));
        lbNome.setText(canzone.getTitolo());

        StringJoiner joiner = new StringJoiner(", ");
        for (Autore autore : autori)
            joiner.add(autore.getNome());
        String autoriString = joiner.toString();

        lbAutore.setText(autoriString.isEmpty() ? "Nessun autore disponibile" : autoriString);

        lbData.setText(canzone.getData());
        lbDurata.setText(canzone.getDurata());

        if (utente != null) {
            mbPlaylist.getItems().clear();
            if (playlists != null) {
                for (Playlist playlist : playlists) {
                    mbPlaylist.getItems().add(new MenuItem(playlist.getNome()));
                    // Aggiungo l'azione per aggiungere la canzone alla playlist
                    mbPlaylist.getItems().get(mbPlaylist.getItems().size() - 1).setOnAction(event -> {
                        try {
                            RemoteManager.getInstance().getRemotePlaylist().addCanzone(playlist.getID(),
                                    canzone.getID());
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                    });
                }
            } else {
                gridPane.getChildren().remove(mbPlaylist);
                gridPane.getColumnConstraints().remove(5);
            }
        } else {
            gridPane.getChildren().remove(mbPlaylist);
            gridPane.getColumnConstraints().remove(5);
        }
    }

    /**
     * Apre la schermata relativa alla visualizzazione delle informazioni di una
     * canzone.
     */
    @FXML
    public void onClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/components/songInfo.fxml"));
            SongInfo songInfoController = new SongInfo(utente, canzone, autori);
            loader.setController(songInfoController);
            Parent songInfoRoot = loader.load();

            borderPane.setCenter(songInfoRoot);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onMouseEntered(MouseEvent event) {
        GridPane gridPane = (GridPane) event.getSource();
        animateBackgroundAndText(gridPane,
                new Background(new BackgroundFill(Color.rgb(128, 128, 128, 0.7), null, null)),
                Color.GREEN);
    }

    @FXML
    private void onMouseExited(MouseEvent event) {
        GridPane gridPane = (GridPane) event.getSource();
        animateBackgroundAndText(gridPane, new Background(new BackgroundFill(initialBackgroundColor, null, null)),
                Color.BLACK);
    }

    // Animazzione per il cambio di colore del contenuto della GridPane
    private void animateBackgroundAndText(GridPane gridPane, Background targetBackground, Color targetTextColor) {
        List<Label> labelsToAnimate = List.of(lbNome, lbAutore, lbData, lbDurata, lbEmozione);

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(gridPane.backgroundProperty(), targetBackground)),
                new KeyFrame(Duration.millis(200), new KeyValue(gridPane.backgroundProperty(), targetBackground)));

        for (Label label : labelsToAnimate) {
            timeline.getKeyFrames().addAll(
                    new KeyFrame(Duration.ZERO, new KeyValue(label.textFillProperty(), label.getTextFill())),
                    new KeyFrame(Duration.millis(200), new KeyValue(label.textFillProperty(), targetTextColor)));
        }
        timeline.play();
    }
}
