/*
Bindella Mattia
Davide Lo Mundo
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
 * Handles user authentication. It dynamically loads the login or registration
 * component.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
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
        // Load the image into the ImageView during initialization.
        Image image = new Image("/img/logoES.png");
        logo.setImage(image);
        // Load the login view into the anchor pane.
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

    // Loads the registration component.
    @FXML
    private void goToSignIn() {
        loadComponent("/components/registrazione.fxml");
        btnToSignIn.setVisible(false);
        btnToLogin.setVisible(true);
        btnToHome.setVisible(false);
    }

    // Loads the login component.
    @FXML
    private void goToLogin() {
        loadComponent("/components/login.fxml");
        btnToSignIn.setVisible(true);
        btnToLogin.setVisible(false);
        btnToHome.setVisible(true);
    }

    // Loads the main application window.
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

            // Create the scene and size it proportionally.
            Scene scene = new Scene(root, screenWidth * 0.8, screenHeight * 0.7);
            stage.setTitle("EmotionalSongs");
            stage.getIcons().add(new Image("/img/logoES.png"));
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Loads an icon into a button.
    private void setButtonIcon(Button button, String path) {
        ImageView image = new ImageView(path);
        image.setFitWidth(20);
        image.setFitHeight(20);
        image.setStyle("-fx-fill: #000000");
        button.setGraphic(image);
    }
}