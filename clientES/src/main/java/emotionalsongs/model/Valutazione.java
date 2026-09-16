package emotionalsongs.model;

import java.io.Serializable;
import java.rmi.RemoteException;

import emotionalsongs.remote.RemoteValutazione;
import emotionalsongs.util.RemoteManager;

/**
 * Represents a song rating with score, comment, and emotion.
 * 
 * Implements {@code Serializable} so the object can be serialized and sent
 * between client and server.
 * Implementa l'interfaccia {@link RemoteValutazione} per permettere di chiamare i
 * metodi remoti.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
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
    * Creates an empty {@code Valutazione} instance.
    * 
    * @throws RemoteException if a remote communication error occurs.
     */
    public Valutazione() throws RemoteException {
        super();
    }

    /**
    * Creates a parameterized rating instance.
    * 
    * @param voto       the rating score.
    * @param commento   the rating comment.
    * @param emozione the associated emotion.
    * @param idCanzone  the rated song ID.
    * @param username   the username of the user who submitted the rating.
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
    * @return an array containing the total counts for each emotion.
    * @param idCanzone the song ID whose emotions should be retrieved.
    * @throws RemoteException if a remote communication error occurs.
     */
    public int[] getContEmozioni(String idCanzone) throws RemoteException {
        return RemoteManager.getInstance().getRemoteValutazione().getContEmozioni(idCanzone);
    }

    /**
    * Returns a color for an emotion label.
    * 
    * @return the color name for the label.
    * @param number the emotion index.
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
    * Returns a {@code String} containing all rating data.
    * 
    * @return a {@code String} containing all rating data.
     */
    @Override
    public String toString() {
        return emozione.toString();
    }
}
