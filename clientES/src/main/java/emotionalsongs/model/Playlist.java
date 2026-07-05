package emotionalsongs.model;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.util.ArrayList;

import emotionalsongs.remote.RemotePlaylist;
import emotionalsongs.util.RemoteManager;

/**
 * La classe Playlist modella il concetto di playlist come contenitore di brani
 * musicali.
 * 
 * Implementa {@code Serializable} per permettere la serializzazione e la
 * trasmissione dell'oggetto tra client e server.
 * Implementa l'interfaccia {@link RemotePlaylist} per permettere di chiamare i
 * metodi remoti.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class Playlist implements Serializable, RemotePlaylist {
    // Attributi
    private static final long serialVersionUID = 1L;
    private int ID;
    private String nome;
    private String username;

    /**
     * Costruttore per la creazione di un oggetto {@code Playlist} senza parametri.
     * 
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public Playlist() throws RemoteException {
        super();
    }

    /**
     * Costruttore per la creazione di un oggetto Playlist con i parametri.
     * 
     * @param ID       ID della playlist.
     * @param nome     nome della playlist.
     * @param username username dell'utente proprietario della playlist.
     */
    public Playlist(int ID, String nome, String username) {
        this.ID = ID;
        this.nome = nome;
        this.username = username;
    }

    /**
     * Restituisce l'ID della playlist
     * 
     * @return ID della playlist.
     */
    public int getID() {
        return this.ID;
    }

    /**
     * Restituisce il nome della playlist.
     * 
     * @return nome della playlist.
     */
    public String getNome() {
        return this.nome;
    }

    /**
     * Restituisce l'username dell'utente proprietario della playlist.
     * 
     * @return username dell'utente proprietario della playlist.
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Permette di memorizzare una playlist in archivio gestendo virtualmente
     * l'univocità dell'ID.
     * 
     * @param nome     nome della playlist.
     * @param username username dell'utente proprietario della playlist.
     */
    public void RegistraPlaylist(String nome, String username) {
       return;
    }

    /**
     * Permette di aggiungere una canzone alla playlist corrente.
     * 
     * @param idPlaylist ID della playlist.
     * @param idCanzone ID della canzone da aggiungere alla playlist corrente.
     */
    public void addCanzone(int idPlaylist, String idCanzone) {
        return;
    }

    /**
     * Restituisce le canzoni di una determinata playlist.
     * 
     * @param idPlaylist ID della playlist.
     * 
     * @return canzoni della playlist.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public ArrayList<Canzone> getCanzoni(int idPlaylist) throws RemoteException {
        return RemoteManager.getInstance().getRemotePlaylist().getCanzoni(idPlaylist);
    }

    /**
     * Override del metodo toString per la definizione di una {@code String}
     * contente tutti i campi di Playlist.
     * 
     * @return {@code String} contenente tutti i dati della playlist.
     */
    @Override
    public String toString() {
        return ID + ", " + nome + ", " + username;
    }
}