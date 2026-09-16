package emotionalsongs.model;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import emotionalsongs.remote.RemoteValutazione;
import emotionalsongs.util.DatabaseManager;

/**
 * Represents a song rating with score, comment, and emotion.
 *
 * Implements Serializable so the object can be serialized and sent between
 * client and server.
 * Implements RemoteValutazione to expose remote operations.
 *
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 *
 * @version 3.0
 * @since 2026-09-16
 */
public class Valutazione implements Serializable, RemoteValutazione {
    private static final long serialVersionUID = 1L;

    private String username;
    private String idCanzone;
    private Emozione emozione;
    private String commento;
    private int voto;

    /**
     * Enumeration of the emotion types that can be associated with a rating.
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
     * Creates an empty Valutazione instance.
     *
     * @throws RemoteException if a remote communication error occurs.
     */
    public Valutazione() throws RemoteException {
        super();
    }

    /**
     * Creates a parameterized rating instance.
     *
     * @param voto the rating score.
     * @param commento the rating comment.
     * @param emozione the associated emotion.
     * @param idCanzone the rated song ID.
     * @param username the username of the user who submitted the rating.
     */
    public Valutazione(int voto, String commento, Emozione emozione, String idCanzone, String username) {
        this.username = username;
        this.idCanzone = idCanzone;
        this.emozione = emozione;
        this.commento = commento;
        this.voto = voto;
    }

    /**
     * Returns the username of the user who submitted the rating.
     *
     * @return the username of the user who submitted the rating.
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Returns the rated song ID.
     *
     * @return the rated song ID.
     */
    public String getIDCanzone() {
        return this.idCanzone;
    }

    /**
     * Returns the associated emotion.
     *
     * @return the associated emotion.
     */
    public Emozione getEmozione() {
        return this.emozione;
    }

    /**
     * Returns the rating comment.
     *
     * @return the rating comment.
     */
    public String getCommento() {
        return this.commento;
    }

    /**
     * Returns the rating score.
     *
     * @return the rating score.
     */
    public int getVoto() {
        return this.voto;
    }

    /**
     * Returns the aggregated emotion counts for a song.
     *
     * @param idCanzone the song ID whose emotions should be retrieved.
     * @return an array containing the total counts for each emotion.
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
     * Restituisce un colore in base al tipo di emozione. Il colore e usato per le
     * etichette mostrate nelle varie schermate dell'applicazione.
     *
     * @param number indice corrispondente all'emozione.
     * @return stringa contenente il colore per l'etichetta.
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
            default:
                return "grey";
        }
    }

    /**
     * Returns a String containing all rating data.
     *
     * @return a String containing all rating data.
     */
    @Override
    public String toString() {
        return "Valutazione{" +
                "username='" + username + '\'' +
                ", idCanzone='" + idCanzone + '\'' +
                ", emozione=" + emozione +
                ", commento='" + commento + '\'' +
                ", voto=" + voto +
                '}';
    }
}
