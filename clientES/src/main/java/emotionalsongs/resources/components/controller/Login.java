package emotionalsongs.resources.components.controller;

import emotionalsongs.remote.RemoteUtente;
import emotionalsongs.resources.view.controller.Primary;
import emotionalsongs.util.RemoteManager;
import emotionalsongs.model.Utente;

import java.net.URL;
import java.rmi.RemoteException;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.animation.*;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Handles the login page.
 * It authenticates the user and opens the main application window when the
 * credentials are valid.
 * If an error occurs, it displays an error message.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
 */
public class Login implements Initializable {

    @FXML
    private TextField tfUsername;

    @FXML
    private PasswordField pfPassword;

    @FXML
    private Button btnLogin;

    @FXML
    private Label lbError;

    private RemoteUtente remoteUtente = RemoteManager.getInstance().getRemoteUtente();
    private FadeTransition fadeIn;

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
        initializeErrorFadeIn();
    }

    // Fade-in animation for the error message.
    private void initializeErrorFadeIn() {
        double fadeDuration = 500;
        fadeIn = new FadeTransition(Duration.millis(fadeDuration), lbError);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.setCycleCount(1);
        fadeIn.setAutoReverse(false);
    }

    // Handles the login action.
    @FXML
    private void handleLogin() throws Exception {
        String username = tfUsername.getText();
        String password = pfPassword.getText();

        try {
            Utente utente = remoteUtente.login(username, password);
            if (utente == null) {
                if (!lbError.isVisible()) {
                    lbError.setVisible(true);
                    fadeIn.playFromStart();
                }
            } else {
                // Open the main application window.
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/primary.fxml"));
                Primary controller = new Primary(utente);
                loader.setController(controller);
                Parent root = (Parent) loader.load();

                Stage stage = new Stage();
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.setTitle("EmotionalSongs");

                // Use the screen dimensions to size the window proportionally.
                Screen screen = Screen.getPrimary();
                double screenWidth = screen.getBounds().getWidth();
                double screenHeight = screen.getBounds().getHeight();

                stage.setMinWidth(screenWidth * 0.7);
                stage.setMinHeight(screenHeight * 0.6);

                stage.setScene(new Scene(root, screenWidth * 0.8, screenHeight * 0.7));
                stage.show();

                ((Stage) tfUsername.getScene().getWindow()).close();
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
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
}