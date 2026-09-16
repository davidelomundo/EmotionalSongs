package emotionalsongs.resources.components.controller;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

import org.mindrot.jbcrypt.BCrypt;

import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

import emotionalsongs.resources.view.controller.Primary;
import emotionalsongs.remote.RemoteUtente;
import emotionalsongs.util.RemoteManager;
import emotionalsongs.model.Utente;
import emotionalsongs.model.Indirizzo;

/**
 * Handles the registration page.
 * It creates a new user account and opens the main application window when the
 * registration is successful.
 * If an error occurs, it displays an error message.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
 */
public class Registrazione implements Initializable {
    @FXML
    private Button btnConfirm;

    @FXML
    private TextField tfName, tfSecondName, tfUsername, tfEmail, tfCodFisc, tfVia, tfCivico, tfCap, tfComune,
            tfProvincia;

    @FXML
    private PasswordField pfPassword;

    @FXML
    private Label lbErrori;

    private RemoteUtente remoteUtente = RemoteManager.getInstance().getRemoteUtente();

    private double time = (double) 500; // Tempo di dissolvenza in millisecondi
    private FadeTransition fadeIn = new FadeTransition(javafx.util.Duration.millis(time));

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
        // Initialize the fade transition once the view is loaded.
        fadeIn.setNode(lbErrori);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.setCycleCount(1);
        fadeIn.setAutoReverse(false);
    }

    // Handles registration by collecting, validating, and submitting the form.
    @FXML
    private void handleSignIn() throws SQLException {
        lbErrori.setVisible(false);
        String nome = tfName.getText();
        String cognome = tfSecondName.getText();
        String username = tfUsername.getText();
        String email = tfEmail.getText();
        String codFisc = tfCodFisc.getText();
        String via = tfVia.getText();
        int civico = tfCivico.getText().equals("") ? 0 : Integer.parseInt(tfCivico.getText());
        String cap = tfCap.getText();
        String comune = tfComune.getText();
        String provincia = tfProvincia.getText();
        String password = BCrypt.hashpw(pfPassword.getText(), BCrypt.gensalt());

        try {
            Utente utente = new Utente(nome, cognome, codFisc,
                    new Indirizzo(via, civico, cap, comune, provincia),
                    email, password, username);
            String result = remoteUtente.Registrazione(utente);
            if (result == null) {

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
            } else {
                showErrorMessage(result);
            }
        } catch (IOException | IllegalArgumentException e1) {
            showErrorMessage(e1.getMessage());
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

    // Displays an error message.
    private void showErrorMessage(String message) {
        if (!lbErrori.isVisible()) {
            lbErrori.setText(message);
            lbErrori.setVisible(true);
            fadeIn.playFromStart();
        }
    }
}
