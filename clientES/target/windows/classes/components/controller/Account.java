package emotionalsongs.resources.components.controller;

import java.net.URL;
import java.rmi.RemoteException;
import java.sql.SQLException;
import java.util.ResourceBundle;

import org.mindrot.jbcrypt.BCrypt;

import javafx.animation.*;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import emotionalsongs.remote.RemoteUtente;
import emotionalsongs.resources.view.controller.Primary;
import emotionalsongs.model.Utente;
import emotionalsongs.model.Indirizzo;
import emotionalsongs.util.RemoteManager;

/**
 * Classe per la gestione della pagina di modifica dei dati dell'utente.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class Account implements Initializable {

    @FXML
    private TextField tfName, tfSecondName, tfCodFisc, tfVia, tfCivico, tfCap, tfComune,
            tfProvincia;

    @FXML
    private PasswordField pfPasswordNew, pfPasswordConfirm;

    @FXML
    private Label lbResult;

    private RemoteUtente remoteUtente = RemoteManager.getInstance().getRemoteUtente();
    private FadeTransition fadeIn;

    private Utente utente;
    private Primary primary;

    /**
     * Costruttore per la creazione di un oggetto controller {@code Account}
     * parametrizzato.
     * 
     * @param utente  utente che ha effettuato l'accesso.
     * @param primary controller della pagina principale.
     */
    public Account(Utente utente, Primary primary) {
        this.utente = utente;
        this.primary = primary;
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
        setFadeTransition();
        populateFields();
    }

    // Animazione per il messaggio di risultato.
    private void setFadeTransition() {
        fadeIn = new FadeTransition(Duration.millis(500), lbResult);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);
        fadeIn.setCycleCount(1);
        fadeIn.setAutoReverse(false);
    }

    // Popola i campi con i dati dell'utente.
    private void populateFields() {
        tfName.setText(utente.getNome());
        tfSecondName.setText(utente.getCognome());
        tfCodFisc.setText(utente.getCodFiscale());
        Indirizzo indirizzo = utente.getIndirizzo();
        tfVia.setText(indirizzo.getVia());
        tfCivico.setText(Integer.toString(indirizzo.getCivico()));
        tfCap.setText(indirizzo.getCap());
        tfComune.setText(indirizzo.getComune());
        tfProvincia.setText(indirizzo.getProvincia());
    }

    // Aggiorna i dati dell'utente.
    @FXML
    private void update() throws RemoteException, SQLException {
        try {
            String newPassword = pfPasswordNew.getText();
            String confirmPassword = pfPasswordConfirm.getText();

            String nome = tfName.getText();
            String cognome = tfSecondName.getText();
            String codFisc = tfCodFisc.getText();
            String via = tfVia.getText();
            int civico = Integer.parseInt(tfCivico.getText());
            String cap = tfCap.getText();
            String comune = tfComune.getText();
            String provincia = tfProvincia.getText();

            Indirizzo indirizzo = new Indirizzo(via, civico, cap, comune, provincia);
            Utente utente;

            if (newPassword.isEmpty() && confirmPassword.isEmpty()) {
                utente = new Utente(nome, cognome, codFisc, indirizzo,
                        this.utente.getEmail(), this.utente.getPassword(), this.utente.getUsername());
            } else {
                if (newPassword.equals(confirmPassword)) {
                    utente = new Utente(nome, cognome, codFisc, indirizzo,
                            this.utente.getEmail(), BCrypt.hashpw(newPassword, BCrypt.gensalt()),
                            this.utente.getUsername());
                } else {
                    showResultMessage("Le password non coincidono", Color.RED);
                    return;
                }
            }

            String result = remoteUtente.update(utente);
            if (result == null) {
                showResultMessage("Modifiche effettuate con successo", Color.GREEN);
                primary.setUtente(utente);
            } else {
                showResultMessage("Errore: " + result, Color.RED);
            }
        } catch (NumberFormatException e) {
            showResultMessage("Il numero civico deve essere un numero valido", Color.RED);
        }
    }

    // Mostra il messaggio di risultato.
    private void showResultMessage(String message, Color color) {
        lbResult.setText(message);
        lbResult.setTextFill(color);
        lbResult.setVisible(true);
        fadeIn.playFromStart();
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