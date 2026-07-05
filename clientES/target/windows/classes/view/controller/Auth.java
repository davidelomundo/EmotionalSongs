/*
Bindella Mattia (748239, VA)
Riccardo Grazioli (748701, VA)
Davide Lo Mundo (748745, VA)
*/

package emotionalsongs.resources.view.controller;

import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * Classe per la gestione dell'autenticazione dell'utente. Carica il componente
 * di login o di registrazione dinamicamente.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class Auth implements Initializable {
    @FXML
    private ImageView logo;

    @FXML
    private AnchorPane apLogin;

    @FXML
    Button btnToSignIn, btnToLogin, btnToHome;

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
        // Carica l'immagine nell'ImageView durante l'inizializzazione
        Image image = new Image("/img/logoES.png");
        logo.setImage(image);
        // carica lo stage login.fxml nell'anchor pane login
        try {
            FXMLLoader loaderLogin = new FXMLLoader(getClass().getResource("/components/login.fxml"));
            apLogin.getChildren().add(loaderLogin.load());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setButtonIcon(btnToHome, "/img/home.png");
    }

    /**
     * Metodo per il caricamento di un componente FXML all'interno di un AnchorPane.
     * 
     * @param fxmlPath percorso del file FXML da caricare.
     */
    private void loadComponent(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent component = loader.load();
            apLogin.getChildren().clear();
            apLogin.getChildren().add(component);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Metodo per il caricamento del componente di registrazione.
    @FXML
    private void goToSignIn() {
        loadComponent("/components/registrazione.fxml");
        btnToSignIn.setVisible(false);
        btnToLogin.setVisible(true);
        btnToHome.setVisible(false);
    }

    // Metodo per il caricamento del componente di login.
    @FXML
    private void goToLogin() {
        loadComponent("/components/login.fxml");
        btnToSignIn.setVisible(true);
        btnToLogin.setVisible(false);
        btnToHome.setVisible(true);
    }

    // Metodo per il caricamento della schermata principale.
    @FXML
    private void goToHome() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/primary.fxml"));
            Primary controller = new Primary(null);
            loader.setController(controller);
            Parent root = loader.load();

            Stage stage = (Stage) btnToHome.getScene().getWindow();

            Screen screen = Screen.getPrimary();
            double screenWidth = screen.getBounds().getWidth();
            double screenHeight = screen.getBounds().getHeight();

            stage.setMinWidth(screenWidth * 0.5);
            stage.setMinHeight(screenHeight * 0.5);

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

    // Metodo per il caricamento di un'icona all'interno di un bottone.
    private void setButtonIcon(Button button, String path) {
        ImageView image = new ImageView(path);
        image.setFitWidth(20);
        image.setFitHeight(20);
        image.setStyle("-fx-fill: #000000");
        button.setGraphic(image);
    }
}