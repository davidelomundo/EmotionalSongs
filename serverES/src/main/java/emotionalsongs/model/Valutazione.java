package emotionalsongs.model;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.sql.*;

import emotionalsongs.remote.RemoteValutazione;
import emotionalsongs.util.DatabaseManager;

/**
 * La classe Valutazione modella il concetto di valutazione come un insieme di
 * attributi che rappresentano il voto, il commento e l'emozione associati ad
 * una canzone.
 * 
 * Implementa {@code Serializable} per permettere la serializzazione e la
 * trasmissione dell'oggetto tra client e server.
 * Implementa l'interfaccia {@link RemoteValutazione} per permettere di chiamare i
 * metodi remoti.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class Valutazione implements Serializable, RemoteValutazione {
    // Attributi
    private static final long serialVersionUID = 1L;
    private String username;
    private String idCanzone;
    private Emozione emozione;
    private String commento;
    private int voto;

    /**
     * Uso di una struttura dati enumerativa per la definizione dei tipi di emozioni
     * che possono essere associate ad una valutazione.
     */
    public enum Emozione {
        Amazement,
        Solemnity,
        Tenderness,
        Nostalgia,
        Calmness,
        Power,
        Joy,
        Tension,
        Sadness
    }

    /**
     * Costruttore per la creazione di un oggetto {@code Valutazione} senza
     * parametri.
     * 
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public Valutazione() throws RemoteException {
        super();
    }

    /**
     * Costruttore per la creazione di un oggetto {@code Valutazione}
     * parametrizzato.
     * 
     * @param voto       voto associato alla valutazione.
     * @param commento   commento associato alla valutazione.
     * @param emozione emozione associata alla valutazione.
     * @param idCanzone  id della canzone valutata.
     * @param username   username dell'utente che ha effettuato la valutazione.
     */
    public Valutazione(int voto, String commento, Emozione emozione, String idCanzone, String username) {
        this.username = username;
        this.idCanzone = idCanzone;
        this.emozione = emozione;
        this.commento = commento;
        this.voto = voto;
    }

    /**
     * Restituisce l'ID dell'utente che ha effettuato la valutazione.
     * 
     * @return ID dell'utente che ha effettuato la valutazione.
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Restituisce l'ID della canzone valutata.
     * 
     * @return ID della canzone valutata.
     */
    public String getIDCanzone() {
        return this.idCanzone;
    }

    /**
     * Restituisce l'emozione associata alla valutazione.
     * 
     * @return emozione associata alla valutazione.
     */
    public Emozione getEmozione() {
        return this.emozione;
    }

    /**
     * Restituisce il commento associato alla valutazione.
     * 
     * @return commento associato alla valutazione.
     */
    public String getCommento() {
        return this.commento;
    }

    /**
     * Restituisce il voto associato alla valutazione.
     * 
     * @return voto associato alla valutazione.
     */
    public int getVoto() {
        return this.voto;
    }

    /**
     * Restituisce un array di interi con la somma delle diverse emozioni registrate
     * da una canzone.
     * 
     * @return array che somma il numero di emozioni registrate per ogni tipo.
     * @param idCanzone id della canzone di cui si vogliono conoscere le emozioni.
     */
    public int[] getContEmozioni(String idCanzone) {
        int[] cont = new int[Emozione.values().length];
        String query = "SELECT emozione, voto FROM valutazioni WHERE idCanzone = ?";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, idCanzone);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    Emozione emozione = Emozione.valueOf(resultSet.getString("emozione"));
                    int voto = resultSet.getInt("voto");
                    cont[emozione.ordinal()] += voto;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cont;
    }

    /**
     * Restituisce un colore in base al tipo di emozione. Il colore è usato per le
     * etichette mostrate nelle varie schermate dell'applicazione.
     * 
     * @return stringa contenente il colore per l'etichetta.
     * @param number indice corrispondente all'emozione.
     * 
     */
    public static String getColor(int number) {
        switch (number) {
            case 0:
                return "yellow";
            case 1:
                return "purple";
            case 2:
                return "pink";
            case 3:
                return "orange";
            case 4:
                return "aqua";
            case 5:
                return "red";
            case 6:
                return "green";
            case 7:
                return "crimson";
            case 8:
                return "blue";
        }
        return "grey";
    }

    /**
     * Override del metodo toString per la definizione di una {@code String}
     * contente tutti i campi di Valutazione.
     * 
     * @return {@code String} contenente tutti i dati della valutazione.
     */
    @Override
    public String toString() {
        return emozione.toString();
    }
}
