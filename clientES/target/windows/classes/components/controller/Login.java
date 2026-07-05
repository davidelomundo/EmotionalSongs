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
 * Classe per la gestione della pagina di login.
 * Permette di effettuare il login e di accedere alla pagina principale
 * dell'applicazione.
 * In caso di errore, mostra un messaggio di errore.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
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

    // Animazione per il messaggio di errore.
    private void initializeErrorFadeIn() {
        double fadeDuration = 500;
        fadeIn = new FadeTransition(Duration.millis(fadeDuration), lbError);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.setCycleCount(1);
        fadeIn.setAutoReverse(false);
    }

    // Metodo per la gestione del login.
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
                // Apertura primary.fxml
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/primary.fxml"));
                Primary controller = new Primary(utente);
                loader.setController(controller);
                Parent root = (Parent) loader.load();

                Stage stage = new Stage();
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.setTitle("EmotionalSongs");

                // Ottenimento delle dimensioni dello schermo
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
}