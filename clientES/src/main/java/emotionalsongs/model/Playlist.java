package emotionalsongs.model;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.util.ArrayList;

import emotionalsongs.remote.RemotePlaylist;
import emotionalsongs.util.RemoteManager;

/**
 * Represents a playlist as a container for songs.
 * 
 * Implements {@code Serializable} so the object can be serialized and sent
 * between client and server.
 * Implementa l'interfaccia {@link RemotePlaylist} per permettere di chiamare i
 * metodi remoti.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
 */
public class Playlist implements Serializable, RemotePlaylist {
    // Attributi
    private static final long serialVersionUID = 1L;
    private int ID;
    private String nome;
    private String username;

    /**
    * Creates an empty {@code Playlist} instance.
    * 
    * @throws RemoteException if a remote communication error occurs.
     */
    public Playlist() throws RemoteException {
        super();
    }

    /**
    * Creates a parameterized playlist instance.
    * 
    * @param ID       the playlist ID.
    * @param nome     the playlist name.
    * @param username the owner username.
     */
    public Playlist(int ID, String nome, String username) {
        this.ID = ID;
        this.nome = nome;
        this.username = username;
    }

    /**
    * Returns the playlist ID.
    * 
    * @return the playlist ID.
     */
    public int getID() {
        return this.ID;
    }

    /**
    * Returns the playlist name.
    * 
    * @return the playlist name.
     */
    public String getNome() {
        return this.nome;
    }

    /**
    * Returns the owner username.
    * 
    * @return the owner username.
     */
    public String getUsername() {
        return this.username;
    }

    /**
    * Registers a playlist in the archive while preserving ID uniqueness.
    * 
    * @param nome     the playlist name.
    * @param username the owner username.
     */
    public void RegistraPlaylist(String nome, String username) {
       return;
    }

    /**
    * Adds a song to the current playlist.
    * 
    * @param idPlaylist the playlist ID.
    * @param idCanzone the song ID to add.
     */
    public void addCanzone(int idPlaylist, String idCanzone) {
        return;
    }

    /**
    * Returns the songs in a playlist.
    * 
    * @param idPlaylist the playlist ID.
    * 
    * @return the songs in the playlist.
    * @throws RemoteException if a remote communication error occurs.
     */
    public ArrayList<Canzone> getCanzoni(int idPlaylist) throws RemoteException {
        return RemoteManager.getInstance().getRemotePlaylist().getCanzoni(idPlaylist);
    }

    /**
    * Returns a {@code String} containing all playlist data.
    * 
    * @return a {@code String} containing all playlist data.
     */
    @Override
    public String toString() {
        return ID + ", " + nome + ", " + username;
    }
}