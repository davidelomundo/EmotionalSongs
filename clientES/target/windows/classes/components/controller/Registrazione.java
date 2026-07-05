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
 * Classe per la gestione della pagina di registrazione.
 * Permette di effettuare la registrazione e di accedere alla pagina principale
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
        // Metodo chiamato quando l'interfaccia grafica è stata caricata
        // Puoi eseguire inizializzazioni qui
        fadeIn.setNode(lbErrori);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.setCycleCount(1);
        fadeIn.setAutoReverse(false);
    }

    // Metodo per la gestione della registrazione. Prende tutti i valori, ne
    // verifica la correttezza, e crea il nuovo utente.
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

                // Carica la pagina principale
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
            } else {
                showErrorMessage(result);
            }
        } catch (IOException | IllegalArgumentException e1) {
            showErrorMessage(e1.getMessage());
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

    // Mostra un messaggio di errore
    private void showErrorMessage(String message) {
        if (!lbErrori.isVisible()) {
            lbErrori.setText(message);
            lbErrori.setVisible(true);
            fadeIn.playFromStart();
        }
    }
}
