package emotionalsongs.remote;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

import emotionalsongs.model.Canzone;
import emotionalsongs.model.Playlist;

/**
 * Interfaccia remota per le operazioni di {@link Playlist}.
 * Estende l'interfaccia {@code Remote} per implementare l'RMI e permettere la
 * comunicazione remota tra client e server.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public interface RemotePlaylist extends Remote {
    /**
     * Permette di memorizzare una playlist in archivio gestendo virtualmente
     * l'univocità dell'ID.
     * 
     * @param nome     nome della playlist da memorizzare.
     * @param username username dell'utente proprietario della playlist.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public void RegistraPlaylist(String nome, String username) throws RemoteException;

    /**
     * Permette di aggiungere una canzone alla playlist corrente.
     * 
     * @param idPlaylist ID della playlist.
     * @param idCanzone  ID della canzone da aggiungere alla playlist.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public void addCanzone(int idPlaylist, String idCanzone) throws RemoteException;

    /**
     * Cerca le canzoni della playlist nel database e le restituisce.
     * 
     * @param idPlaylist ID della playlist.
     * @return lista contenente le canzoni della playlist.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public ArrayList<Canzone> getCanzoni(int idPlaylist) throws RemoteException;
}