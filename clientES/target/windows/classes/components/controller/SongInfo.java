package emotionalsongs.resources.components.controller;

import java.net.URL;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javafx.animation.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import emotionalsongs.model.*;
import emotionalsongs.model.Valutazione.Emozione;
import emotionalsongs.remote.RemoteCanzone;
import emotionalsongs.remote.RemoteValutazione;
import emotionalsongs.util.RemoteManager;

/**
 * Classe per la gestione della pagina di visualizzazione delle informazioni di
 * una canzone.
 * Mostra le informazioni della canzone e le sue valutazioni e permette di
 * aggiungere una valutazione.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class SongInfo implements Initializable {
    @FXML
    private Label lbTitolo, lbData, lbDurata, lbAutore;

    @FXML
    private BarChart<String, Number> bcValutazioni;

    @FXML
    private ComboBox<String> cbEmozione;

    @FXML
    private ComboBox<String> cbVoto;

    @FXML
    private TextField tfCommento;

    @FXML
    private Button btnSalva;

    @FXML
    private VBox vbCommenti;

    @FXML
    private Label lbErrori;

    private RemoteCanzone remoteCanzone = RemoteManager.getInstance().getRemoteCanzone();
    private RemoteValutazione remoteValutazione = RemoteManager.getInstance().getRemoteValutazione();

    private Valutazione valutazione;
    private Utente utente;
    private Canzone canzone;
    private ArrayList<Autore> autori;

    private ObservableList<XYChart.Data<String, Number>> chartData = FXCollections.observableArrayList();

    /**
     * Costruttore della classe SongInfo.
     * 
     * @param utente  utente che sta visualizzando la pagina.
     * @param canzone canzone da visualizzare.
     * @param autori  autori della canzone.
     */
    public SongInfo(Utente utente, Canzone canzone, ArrayList<Autore> autori) {
        this.utente = utente;
        this.canzone = canzone;
        this.autori = autori;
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
        setupComboBoxes();
        setupLabels();

        try {
            XYChart.Series<String, Number> series = new XYChart.Series<>(chartData);
            bcValutazioni.getData().add(series);

            setCommenti();
            setGrafico();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    // Metodo necessario per salvare una nuova valutazione eseguita dall'utente.
    // Controlla che i campi siano stati compilati correttamente.
    @FXML
    private void salvaValutazione() {
        if (!cbEmozione.getValue().equals("Emozione") && !cbVoto.getValue().equals("Voto")
                && !(tfCommento.getText().length() > 255)) {
            try {
                createAndSaveValutazione();
                setCommenti();
                setGrafico();
                resetInputFields();
            } catch (Exception e) {
                lbErrori.setText("* Assicurati di aver effettuato l'accesso!");
                lbErrori.setVisible(true);
            }
        } else {
            if (tfCommento.getText().length() > 255) {
                lbErrori.setText("* Il commento non può superare i 256 caratteri");
            } else {
                lbErrori.setText("* Seleziona un'emozione e un voto");
            }
            lbErrori.setVisible(true);
        }
    }

    // Mostra i commenti associati alla canzone.
    private void setCommenti() throws RemoteException {
        vbCommenti.getChildren().clear();
        ArrayList<Valutazione> valutazioni = remoteCanzone.visualizzaEmozioneBrano(canzone.getID());

        for (Valutazione valutazione : valutazioni)
            if (!valutazione.getCommento().isEmpty()) {
                Label label = new Label(" >> " + valutazione.getUsername() + ": " + valutazione.getCommento());
                label.setStyle("-fx-font-size: 14px;");
                vbCommenti.getChildren().add(label);
            }
    }

    // Creazione del grafico a barre che mostra le valutazioni
    private void setGrafico() throws RemoteException {
        chartData.clear();

        int[] cont = remoteValutazione.getContEmozioni(canzone.getID());
        for (int i = 0; i < 9; i++) {
            chartData.add(new XYChart.Data<>(Emozione.values()[i].toString(), cont[i]));
        }
        setColorForBars(cont);
    }

    // Inizializza le ComboBox.
    private void setupComboBoxes() {
        cbEmozione.getItems().addAll("Emozione", "Amazement", "Solemnity", "Tenderness", "Nostalgia", "Calmness",
                "Power", "Joy",
                "Tension", "Sadness");
        cbVoto.getItems().addAll("Voto", "1", "2", "3", "4", "5");
        cbEmozione.setValue("Emozione");
        cbVoto.setValue("Voto");
    }

    // Inizializza le Label.
    private void setupLabels() {
        lbTitolo.setText(canzone.getTitolo());
        lbData.setText(canzone.getData());
        lbDurata.setText(canzone.getDurata());
        String autoriString = autori.isEmpty() ? "Anonimo" : buildAutoriString();
        lbAutore.setText(autoriString);
    }

    // Costruisce la stringa degli autori.
    private String buildAutoriString() {
        StringBuilder autoriStringBuilder = new StringBuilder();
        for (Autore autore : autori)
            autoriStringBuilder.append(autore.getNome()).append(", ");
        return autoriStringBuilder.substring(0, autoriStringBuilder.length() - 2);
    }

    // Crea e salva la valutazione.
    private void createAndSaveValutazione() throws RemoteException {
        Emozione emozione = Emozione.valueOf(cbEmozione.getValue());
        int voto = Integer.parseInt(cbVoto.getValue());
        valutazione = new Valutazione(voto, tfCommento.getText(), emozione, canzone.getID(), utente.getUsername());
        String result = remoteCanzone.inserisciEmozioniBrano(valutazione);
        if (result != null) {
            lbErrori.setText("* " + result);
            lbErrori.setVisible(true);
        }
    }

    // Resetta i campi di input.
    private void resetInputFields() {
        tfCommento.clear();
        cbEmozione.setValue("Emozione");
        cbVoto.setValue("Voto");
    }

    // Colora le barre del grafico.
    private void setColorForBars(int[] cont) {
        for (int j = 0; j < cont.length; j++) {
            XYChart.Data<String, Number> data = chartData.get(j);
            String barColor = "-fx-bar-fill: " + Valutazione.getColor(j) + ";";
            data.getNode().setStyle(barColor);
        }
    }

    // Cambia il colore del testo del bottone quando il cursore entra.
    @FXML
    private void onMouseEntered(MouseEvent event) {
        Button button = (Button) event.getSource();
        animateTextColorChange(button, Color.WHITE);
    }

    // Cambia il colore del testo del bottone quando il cursore esce.
    @FXML
    private void onMouseExited(MouseEvent event) {
        Button button = (Button) event.getSource();
        animateTextColorChange(button, Color.BLACK);
    }

    // Animazione per il cambio di colore del testo del bottone.
    private void animateTextColorChange(Button button, Color targetColor) {
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(button.textFillProperty(), button.getTextFill())),
                new KeyFrame(Duration.millis(200), new KeyValue(button.textFillProperty(), targetColor)));
        timeline.play();
    }
}
