package emotionalsongs.remote;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

import emotionalsongs.model.Canzone;
import emotionalsongs.model.Playlist;

/**
 * Remote interface for {@link Playlist} operations.
 * Extends {@code Remote} to enable RMI communication between client and server.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
 */
public interface RemotePlaylist extends Remote {
    /**
    * Stores a playlist while preserving ID uniqueness.
    * 
    * @param nome     the playlist name.
    * @param username the owner username.
    * @throws RemoteException if a remote communication error occurs.
     */
    public void RegistraPlaylist(String nome, String username) throws RemoteException;

    /**
    * Adds a song to the specified playlist.
    * 
    * @param idPlaylist the playlist ID.
    * @param idCanzone  the song ID.
    * @throws RemoteException if a remote communication error occurs.
     */
    public void addCanzone(int idPlaylist, String idCanzone) throws RemoteException;

    /**
    * Returns the songs contained in a playlist.
    * 
    * @param idPlaylist the playlist ID.
    * @return the songs in the playlist.
    * @throws RemoteException if a remote communication error occurs.
     */
    public ArrayList<Canzone> getCanzoni(int idPlaylist) throws RemoteException;
}