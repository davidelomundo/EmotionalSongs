package emotionalsongs.remote;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

import emotionalsongs.model.Utente;
import emotionalsongs.model.Playlist;

/**
 * Interfaccia remota per le operazioni di {@link Utente}.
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
public interface RemoteUtente extends Remote {
    /**
     * Registra un nuovo utente all'interno del database se l'username non è già
     * stato utilizzato.
     * 
     * @param utente utente da registrare.
     * @return Stringa che indica l'esito dell'operazione.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public String Registrazione(Utente utente) throws RemoteException;

    /**
     * Verifica la correttezza delle credenziali e permette l'autenticazione
     * dell'utente. La correttezza delle credenziali dispone la restituzione del
     * corrispondente oggetto Utente
     * 
     * @param username nome utente inserito in fase di login
     * @param password password inserita in fase di login
     * @return Oggetto Utente se le credenziali sono corrette, null altrimenti.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public Utente login(String username, String password) throws RemoteException;

    /**
     * Ricerca le playlist associate a un dato utente
     * 
     * @param username username dell'utente
     * @return ArrayList di oggetti Playlist
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public ArrayList<Playlist> getPlaylist(String username) throws RemoteException;

    /**
     * Aggiorna gli attributi dell'utente sostiutendo quanto memorizzato nella
     * posizione corrispondente all'identificativo dell'utente.
     * 
     * @param utente Oggetto Utente con le nuove informazioni da aggiornare.
     * @return Stringa che indica l'esito dell'operazione.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public String update(Utente utente) throws RemoteException;
}