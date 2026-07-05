package emotionalsongs;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.image.Image;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.IOException;

import emotionalsongs.resources.view.controller.Primary;
import emotionalsongs.util.RemoteManager;

/**
 * Classe App per l'avvio dell'applicazione JavaFX.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 * 
 * @see javafx.application.Application
 */
public class EmotionalSongs extends Application {
    /**
     * Metodo main per l'avvio dell'applicazione JavaFX.
     * 
     * @param args argomenti passati da linea di comando.
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Metodo start per l'avvio dell'applicazione JavaFX.
     * 
     * @param primaryStage stage principale dell'applicazione
     * @throws IOException se si verifica un errore durante il caricamento della
     *                     scena.
     */
    @Override
    public void start(Stage primaryStage) throws IOException {
        RemoteManager.getInstance();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/primary.fxml"));
        Primary controller = new Primary(null);
        loader.setController(controller);
        Parent root = loader.load();

        // Ottenimento delle dimensioni dello schermo
        Screen screen = Screen.getPrimary();
        double screenWidth = screen.getBounds().getWidth();
        double screenHeight = screen.getBounds().getHeight();

        primaryStage.setMinWidth(screenWidth * 0.7);
        primaryStage.setMinHeight(screenHeight * 0.6);

        // Creazione della scena e impostazione delle dimensioni proporzionali
        Scene scene = new Scene(root, screenWidth * 0.8, screenHeight * 0.7);
        primaryStage.setTitle("EmotionalSongs");
        primaryStage.getIcons().add(new Image("/img/logoES.png"));
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}