package emotionalsongs.resources.components.controller;

import java.io.IOException;
import java.net.URL;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.util.Duration;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import emotionalsongs.model.*;
import emotionalsongs.remote.RemoteCanzone;
import emotionalsongs.remote.RemoteUtente;
import emotionalsongs.util.RemoteManager;

/**
 * Handles the main application page.
 * It shows the songs stored in the database and supports filtering.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
 */
public class Home implements Initializable {
    private BorderPane borderPane;

    @FXML
    private GridPane gpLegenda;

    @FXML
    private TextField tfTitolo, tfNomeAutore, tfAnno;

    @FXML
    private Button btnPrevious, btnNext;

    @FXML
    private VBox vBox;

    @FXML
    private ComboBox<String> cbFiltro;

    private static final int LIMIT = 50;
    private int offset = 0;

    private RemoteUtente remoteUtente = RemoteManager.getInstance().getRemoteUtente();
    private RemoteCanzone remoteCanzone = RemoteManager.getInstance().getRemoteCanzone();
    private Utente utente;

    /**
    * Creates the home controller.
    *
    * @param utente the currently authenticated user, or null when no user is
    *               logged in.
    * @param borderPane the application's main {@code BorderPane}.
     */
    public Home(Utente utente, BorderPane borderPane) {
        this.utente = utente;
        this.borderPane = borderPane;
    }

    /**
    * Called after the FXML root has been processed.
    *
    * @param location the URL used to resolve relative paths for the root object,
    *                 or null when unavailable.
    * @param resources the resource bundle used for localization, or null when
    *                  unavailable.
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cbFiltro.getItems().addAll("Title", "Author and year");
        if (utente != null) {
            // Add a dedicated sidebar column for logged-in users.
            ColumnConstraints nuovaColonna = new ColumnConstraints();
            nuovaColonna.setPercentWidth(20);
            gpLegenda.getColumnConstraints().add(nuovaColonna);
        }
        loadSongs();
    }

    // Loads the songs into the scroll pane.
    private void loadSongs() {
        ArrayList<Canzone> canzoni = retrieveCanzoni();

        vBox.getChildren().clear();
        for (Canzone canzone : canzoni)
            loadRowSong(canzoni.indexOf(canzone) + 1 + offset, canzone);
    }

    // Retrieves songs from the database.
    private ArrayList<Canzone> retrieveCanzoni() {
        ArrayList<Canzone> canzoni = new ArrayList<>();
        try {
            canzoni = remoteCanzone.cercaBranoMusicale(offset, LIMIT);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return canzoni;
    }

    // Loads a single song row.
    private void loadRowSong(int numero, Canzone canzone) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/components/rowSong.fxml"));
            ArrayList<Playlist> playlists = new ArrayList<>();

            if (utente != null)
                playlists = remoteUtente.getPlaylist(utente.getUsername());

            SongRow controller = new SongRow(utente, numero, canzone, playlists, borderPane);
            loader.setController(controller);
            vBox.getChildren().add(loader.load());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Moves forward through the song list by increasing the offset.
    @FXML
    private void onClickNext() throws RemoteException, SQLException {
        offset += LIMIT;
        if (cbFiltro.getSelectionModel().isEmpty())
            loadSongs();
        else
            loadSongsWithFilter();

    }

    // Moves backward through the song list by decreasing the offset.
    @FXML
    private void onClickPrevious() throws RemoteException, SQLException {
        if (offset >= LIMIT) {
            offset -= LIMIT;
            if (cbFiltro.getSelectionModel().isEmpty())
                loadSongs();
            else
                loadSongsWithFilter();
        }
    }

    // Handles song search.
    @FXML
    private void onKeyRicerca(KeyEvent event) throws RemoteException, SQLException {
        if (event.getCode() == KeyCode.ENTER) {
            this.loadSongsWithFilter();
        }
    }

    // Handles selection of the search filter.
    @FXML
    private void setFiltro() {
        String selectedItem = cbFiltro.getSelectionModel().getSelectedItem();

        tfTitolo.setVisible("Title".equals(selectedItem));
        tfNomeAutore.setVisible("Author and year".equals(selectedItem));
        tfAnno.setVisible("Author and year".equals(selectedItem));
    }

    // Changes the button text color when the pointer enters.
    @FXML
    private void onMouseEntered(MouseEvent event) {
        animateTextColorChange((Button) event.getSource(), Color.WHITE);
    }

    // Changes the button text color when the pointer exits.
    @FXML
    private void onMouseExited(MouseEvent event) {
        animateTextColorChange((Button) event.getSource(), Color.BLACK);
    }

    // Animates the button text color transition.
    private void animateTextColorChange(Button button, Color targetColor) {
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(button.textFillProperty(), button.getTextFill())),
                new KeyFrame(Duration.millis(200), new KeyValue(button.textFillProperty(), targetColor)));
        timeline.play();
    }

    // Loads songs using the selected filter.
    private void loadSongsWithFilter() throws RemoteException {
        ArrayList<Canzone> canzoni = new ArrayList<>();
        if (cbFiltro.getSelectionModel().getSelectedItem().equals("Title"))
            canzoni = remoteCanzone.cercaBranoMusicale(tfTitolo.getText(), offset, LIMIT);
        else
            canzoni = remoteCanzone.cercaBranoMusicale(tfNomeAutore.getText(), Integer.parseInt(tfAnno.getText()), offset, LIMIT);

        vBox.getChildren().clear();
        for (Canzone canzone : canzoni)
            loadRowSong(canzoni.indexOf(canzone) + 1 + offset, canzone);
    }
}
