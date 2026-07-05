/*
Bindella Mattia (748239, VA)
Riccardo Grazioli (748701, VA)
Davide Lo Mundo (748745, VA)
*/

package emotionalsongs.resources.view.controller;

import javafx.animation.*;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.*;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.util.*;

import emotionalsongs.model.*;
import emotionalsongs.remote.RemotePlaylist;
import emotionalsongs.remote.RemoteUtente;
import emotionalsongs.resources.components.controller.Account;
import emotionalsongs.resources.components.controller.Home;
import emotionalsongs.resources.components.controller.PlaylistInfo;
import emotionalsongs.util.RemoteManager;

/**
 * Questa classe è il controller per la vista principale dell'applicazione.
 * Gestisce la navigazione principale, l'interazione dell'utente e il
 * caricamento di pagine.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class Primary implements Initializable {
    @FXML
    private BorderPane borderPane;

    @FXML
    private Button btnHome, btnAccount, btnLogout;

    @FXML
    private VBox vBox;

    private Utente utente;
    private RemotePlaylist remotePlaylist;
    private RemoteUtente remoteUtente;

    /**
     * Costruttore della classe.
     * 
     * @param utente L'utente attualmente connesso. Può essere null se nessun utente
     *               è connesso.
     */
    public Primary(Utente utente) {
        this.utente = utente;
    }

    /**
     * Metodo chiamato dopo che l'elemento radice FXML è stato processato.
     * 
     * @param location L'URL utilizzato per risolvere i percorsi relativi
     *                 dell'oggetto root o null se l'oggetto root non è stato
     *                 risolto.
     * @param resource Il ResourceBundle che viene utilizzato per localizzare
     *                 gli oggetti root, o null se l'oggetto root non è stato
     *                 localizzato.
     */
    @Override
    public void initialize(URL location, ResourceBundle resource) {
        if (utente != null)
            btnLogout.setVisible(true);

        btnAccount.setText(utente == null ? "Accedi" : "Account");
        remotePlaylist = RemoteManager.getInstance().getRemotePlaylist();
        remoteUtente = RemoteManager.getInstance().getRemoteUtente();

        loadPage("/components/home.fxml", new Home(utente, borderPane));

        // Carica le icone dei bottoni
        setButtonIcon(btnHome, "/img/home.png");
        setButtonIcon(btnAccount, "/img/login.png");
        setButtonIcon(btnLogout, "/img/logout.png");
        loadPlaylist();
    }

    /**
     * Imposta l'utente attualmente connesso.
     * 
     * @param utente L'utente attualmente connesso. Può essere null se nessun utente
     *               è connesso.
     */
    public void setUtente(Utente utente) {
        this.utente = utente;
        loadPage("/components/home.fxml", new Home(utente, borderPane));
    }

    // Carica una nuova pagina FXML nel centro del BorderPane.
    private void loadPage(String fxmlPath, Object controller) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            loader.setController(controller);
            Node pageNode = loader.load();
            borderPane.setCenter(pageNode);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Carica le playlist dell'utente nella sidebar.
    private void loadPlaylist() {
        vBox.getChildren().clear();
        try {
            if (utente != null) {
                ArrayList<Playlist> playlists = remoteUtente.getPlaylist(utente.getUsername());
                for (Playlist playlist : playlists) {
                    Button button = new Button(playlist.getNome());
                    button.setOnAction(event -> {
                        loadPage("/components/infoPlaylist.fxml", new PlaylistInfo(playlist, utente, borderPane));
                    });

                    vBox.getChildren().add(button);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Gestisce l'evento di pressione del tasto "Home" nella barra di navigazione.
    @FXML
    private void onClickHome() {
        loadPage("/components/home.fxml", new Home(utente, borderPane));
    }

    // Gestisce l'evento di pressione del tasto "Logout" nella barra di navigazione.
    @FXML
    private void onClickLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/primary.fxml"));
            Primary controller = new Primary(null);
            loader.setController(controller);
            Parent root = loader.load();

            Stage stage = (Stage) btnLogout.getScene().getWindow();

            Screen screen = Screen.getPrimary();
            double screenWidth = screen.getBounds().getWidth();
            double screenHeight = screen.getBounds().getHeight();

            stage.setMinWidth(screenWidth * 0.7);
            stage.setMinHeight(screenHeight * 0.6);

            // Creazione della scena e impostazione delle dimensioni proporzionali
            Scene scene = new Scene(root, screenWidth * 0.8, screenHeight * 0.7);
            stage.setTitle("EmotionalSongs");
            stage.getIcons().add(new Image("/img/logoES.png"));
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Carica la pagina di login o di account a seconda se l'utente è loggato o no.
    @FXML
    private void onClickLogin() {
        if (utente == null) {
            // Carica la pagina di login
            ((Stage) borderPane.getScene().getWindow()).setFullScreen(false);
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/auth.fxml"));
                Parent root = (Parent) loader.load();
                Stage stage = new Stage();
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.setTitle("Authentication");
                stage.setResizable(false);
                stage.setScene(new Scene(root));
                stage.show();

                ((Stage) borderPane.getScene().getWindow()).close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            loadPage("/components/account.fxml", new Account(utente, this));
        }
    }

    // Gestisce l'evento di pressione del tasto invio sulla TextField per la
    // creazione di una nuova playlist.
    @FXML
    private void onKeyNewPlaylist(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER && !((TextField) event.getSource()).getText().isEmpty()) {
            if (utente != null) {
                String nomePlaylist = ((TextField) event.getSource()).getText();

                try {
                    remotePlaylist.RegistraPlaylist(nomePlaylist, utente.getUsername());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                loadPlaylist();
                loadPage("/components/home.fxml", new Home(utente, borderPane));
                ((TextField) event.getSource()).setText("");
            }
        }
    }

    // Gestisce l'evento di entrata del mouse sui bottoni.
    @FXML
    private void onMouseEnteredHome(MouseEvent event) {
        Button button = (Button) event.getSource();
        animateTextColorChange(button, Color.WHITE);
    }

    // Gestisce l'evento di uscita del mouse dai bottoni.
    @FXML
    private void onMouseExitedHome(MouseEvent event) {
        Button button = (Button) event.getSource();
        animateTextColorChange(button, Color.BLACK);
    }

    // Anima il cambio di colore del testo di un pulsante.
    private void animateTextColorChange(Button button, Color targetColor) {
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(button.textFillProperty(), button.getTextFill())),
                new KeyFrame(Duration.millis(200), new KeyValue(button.textFillProperty(), targetColor)));
        timeline.play();
    }

    // Imposta l'icona di un pulsante.
    private void setButtonIcon(Button button, String path) {
        ImageView image = new ImageView(path);
        image.setFitWidth(25);
        image.setFitHeight(25);
        button.setGraphic(image);
    }
}