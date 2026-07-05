package emotionalsongs;

import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;

import emotionalsongs.model.*;
import emotionalsongs.util.DatabaseManager;

/**
 * Classe principale del server. Si occupa di gestire le connessioni in entrata
 * e di creare un thread per ogni client connesso.
 * 
 * Estende l'inferfaccia {@code UnicastRemoteObject} per lasciare che il server
 * possa essere raggiunto da client remoti.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class EmotionalSongs extends UnicastRemoteObject {

	private static Utente pUser = null;
	private static Canzone pSong = null;
	private static Playlist pPlaylist = null;
	private static Valutazione pValues = null;

    /**
     * Costruttore della classe App.
     * 
     * @throws RemoteException se si verifica un errore durante la comunicazione
     *                         remota.
     */
    protected EmotionalSongs() throws RemoteException {
        super();
    }

    /**
     * Metodo main del server. Si occupa di inizializzare il database e di cercare i
     * servizi RMI.
     * 
     * @param args argomenti passati da riga di comando.
     * @throws SQLException    se si verifica un errore durante l'inizializzazione
     *                         del database.
     * @throws RemoteException se si verifica un errore durante la comunicazione
     *                         remota.
     */
    public static void main(String[] args) throws SQLException, RemoteException {
        DatabaseManager.initialize();
        try {
			
			pUser = new Utente();
			pSong = new Canzone();
			pPlaylist = new Playlist();
			pValues = new Valutazione();
			
			
            Registry registry = LocateRegistry.createRegistry(Registry.REGISTRY_PORT);
            registry.rebind("Utente", (Remote) UnicastRemoteObject.exportObject(pUser, 0));
            registry.rebind("Canzone", (Remote) UnicastRemoteObject.exportObject(pSong, 0));
            registry.rebind("Playlist", (Remote) UnicastRemoteObject.exportObject(pPlaylist, 0));
            registry.rebind("Valutazione", (Remote) UnicastRemoteObject.exportObject(pValues, 0));

            // Mantiene il server in esecuzione
            System.out.println("Server RMI in attesa di richieste...");
            while (true) {
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        DatabaseManager.shutdown();
    }
}
