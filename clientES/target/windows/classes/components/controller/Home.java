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
 * Classe per la gestione della pagina principale dell'applicazione.
 * Mostra le canzoni presenti nel database e permette di effettuare una ricerca.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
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
     * Costruttore per la creazione di un oggetto controller {@code Home}
     * parametrizzato.
     * 
     * @param utente     L'utente attualmente connesso. Può essere null se nessun
     *                   utente è connesso.
     * @param borderPane Il {@code BorderPane} principale dell'applicazione.
     */
    public Home(Utente utente, BorderPane borderPane) {
        this.utente = utente;
        this.borderPane = borderPane;
    }

    /**
     * Metodo chiamato dopo che l'elemento radice FXML è stato processato.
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
        cbFiltro.getItems().addAll("Titolo", "Autore e anno");
        if (utente != null) {
            // Crea una nuova colonna
            ColumnConstraints nuovaColonna = new ColumnConstraints();
            nuovaColonna.setPercentWidth(20);
            gpLegenda.getColumnConstraints().add(nuovaColonna);
        }
        loadSongs();
    }

    // Carica le canzoni nello scrollpane.
    private void loadSongs() {
        ArrayList<Canzone> canzoni = retrieveCanzoni();

        vBox.getChildren().clear();
        for (Canzone canzone : canzoni)
            loadRowSong(canzoni.indexOf(canzone) + 1 + offset, canzone);
    }

    // Recupera le canzoni dal database.
    private ArrayList<Canzone> retrieveCanzoni() {
        ArrayList<Canzone> canzoni = new ArrayList<>();
        try {
            canzoni = remoteCanzone.cercaBranoMusicale(offset, LIMIT);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        return canzoni;
    }

    // Carica una riga di canzone.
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

    // Scorre le canzoni in avanti aumentando l'offset.
    @FXML
    private void onClickNext() throws RemoteException, SQLException {
        offset += LIMIT;
        if (cbFiltro.getSelectionModel().isEmpty())
            loadSongs();
        else
            loadSongsWithFilter();

    }

    // Scorre le canzoni indietro diminuendo l'offset.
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

    // Gestisce la ricerca di una canzone.
    @FXML
    private void onKeyRicerca(KeyEvent event) throws RemoteException, SQLException {
        if (event.getCode() == KeyCode.ENTER) {
            this.loadSongsWithFilter();
        }
    }

    // Gestisce la selezione del filtro di ricerca.
    @FXML
    private void setFiltro() {
        String selectedItem = cbFiltro.getSelectionModel().getSelectedItem();

        tfTitolo.setVisible("Titolo".equals(selectedItem));
        tfNomeAutore.setVisible("Autore e anno".equals(selectedItem));
        tfAnno.setVisible("Autore e anno".equals(selectedItem));
    }

    // Cambio di colore del testo del bottone quando il cursore entra.
    @FXML
    private void onMouseEntered(MouseEvent event) {
        animateTextColorChange((Button) event.getSource(), Color.WHITE);
    }

    // Cambio di colore del testo del bottone quando il cursore esce.
    @FXML
    private void onMouseExited(MouseEvent event) {
        animateTextColorChange((Button) event.getSource(), Color.BLACK);
    }

    // Animazione per il cambio di colore del testo del bottone.
    private void animateTextColorChange(Button button, Color targetColor) {
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(button.textFillProperty(), button.getTextFill())),
                new KeyFrame(Duration.millis(200), new KeyValue(button.textFillProperty(), targetColor)));
        timeline.play();
    }

    // Carica le canzoni con il filtro. 
    private void loadSongsWithFilter() throws RemoteException
    {
        ArrayList<Canzone> canzoni = new ArrayList<>();
        if (cbFiltro.getSelectionModel().getSelectedItem().equals("Titolo"))
            canzoni = remoteCanzone.cercaBranoMusicale(tfTitolo.getText(), offset, LIMIT);
        else
            canzoni = remoteCanzone.cercaBranoMusicale(tfNomeAutore.getText(), Integer.parseInt(tfAnno.getText()), offset, LIMIT);

        vBox.getChildren().clear();
        for (Canzone canzone : canzoni)
            loadRowSong(canzoni.indexOf(canzone) + 1 + offset, canzone);
    }
}
