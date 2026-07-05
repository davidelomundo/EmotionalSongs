package emotionalsongs.resources.components.controller;

import java.io.IOException;
import java.net.URL;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

import emotionalsongs.model.Canzone;
import emotionalsongs.model.Playlist;
import emotionalsongs.model.Utente;
import emotionalsongs.remote.RemotePlaylist;
import emotionalsongs.util.RemoteManager;

/**
 * Classe per la gestione della pagina di visualizzazione delle informazioni di
 * una playlist.
 * Mostra le informazioni della playlist e le sue canzoni.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class PlaylistInfo implements Initializable {

    @FXML
    private Label lplaylist;

    private Playlist playlist;

    @FXML
    private VBox vBox;

    private BorderPane borderPane;

    private ArrayList<Canzone> canzoni;

    private RemotePlaylist remotePlaylist = RemoteManager.getInstance().getRemotePlaylist();
    private Utente utente;

    /**
     * Costruttore della classe PlaylistInfo.
     * 
     * @param playlist   playlist da visualizzare.
     * @param utente     utente che sta visualizzando la pagina.
     * @param borderPane BorderPane principale dell'applicazione.
     */
    public PlaylistInfo(Playlist playlist, Utente utente, BorderPane borderPane) {
        this.playlist = playlist;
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
        lplaylist.setText(playlist.getNome());
        loadSongs();
    }

    // Recupera le canzoni della playlist e avvia il caricamento di ogni canzone nel
    // costrutto grafico.
    private void loadSongs() {
        try {
            canzoni = remotePlaylist.getCanzoni(playlist.getID());
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        for (Canzone canzone : canzoni) {
            try {
                loadRowSong(canzoni.indexOf(canzone) + 1, canzone);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // Avvia il caricamento di una riga canzone.
    private void loadRowSong(int numero, Canzone canzone) throws IOException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/components/rowSong.fxml"));

            SongRow controller = new SongRow(utente, numero, canzone, null, borderPane);
            loader.setController(controller);
            vBox.getChildren().add(loader.load());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
