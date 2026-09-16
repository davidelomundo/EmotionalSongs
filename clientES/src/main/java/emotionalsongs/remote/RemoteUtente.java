package emotionalsongs.remote;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

import emotionalsongs.model.Utente;
import emotionalsongs.model.Playlist;

/**
 * Remote interface for {@link Utente} operations.
 * Extends {@code Remote} to enable RMI communication between client and server.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
 */
public interface RemoteUtente extends Remote {
    /**
    * Registers a new user in the database if the username is not already in use.
    * 
    * @param utente the user to register.
    * @return a string describing the result of the operation.
    * @throws RemoteException if a remote communication error occurs.
     */
    public String Registrazione(Utente utente) throws RemoteException;

    /**
    * Validates credentials and authenticates the user.
    * 
    * @param username the username entered during login.
    * @param password the password entered during login.
    * @return a {@code Utente} when the credentials are correct, otherwise null.
    * @throws RemoteException if a remote communication error occurs.
     */
    public Utente login(String username, String password) throws RemoteException;

    /**
    * Retrieves the playlists associated with a user.
    * 
    * @param username the username.
    * @return an {@code ArrayList} of {@code Playlist} objects.
    * @throws RemoteException if a remote communication error occurs.
     */
    public ArrayList<Playlist> getPlaylist(String username) throws RemoteException;

    /**
    * Updates the user's stored attributes.
    * 
    * @param utente the {@code Utente} object containing the new values.
    * @return a string describing the result of the operation.
    * @throws RemoteException if a remote communication error occurs.
     */
    public String update(Utente utente) throws RemoteException;
}