package emotionalsongs.util;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

import io.github.cdimascio.dotenv.Dotenv;
import emotionalsongs.remote.*;

/**
 * Classe per la gestione del database tramite HikariCP
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class RemoteManager {
    private static RemoteManager instance = null;

    private RemoteUtente remoteUtente;
    private RemoteCanzone remoteCanzone;
    private RemotePlaylist remotePlaylist;
    private RemoteValutazione remoteValutazione;

    /**
     * Costruttore privato per evitare la creazione di più istanze della classe.
     * 
     * @throws RemoteException   se si verifica un errore durante la comunicazione
     *                           remota.
     * 
     * @throws NotBoundException se il nome specificato non è associato a nessun
     *                           oggetto remoto registrato.
     */
    private RemoteManager() {
        Dotenv dotenv = Dotenv.configure().filename("config.env").load();
        String rmiHost = dotenv.get("RMI_HOST");

        if (rmiHost == null || rmiHost.isEmpty()) {
            rmiHost = "localhost";
        } else {
            try {
                Registry registry = LocateRegistry.getRegistry(rmiHost, Registry.REGISTRY_PORT);
                remoteUtente = (RemoteUtente) UnicastRemoteObject.exportObject(registry.lookup("Utente"), 0);
                remoteCanzone = (RemoteCanzone) UnicastRemoteObject.exportObject(registry.lookup("Canzone"), 0);
                remotePlaylist = (RemotePlaylist) UnicastRemoteObject.exportObject(registry.lookup("Playlist"), 0);
                remoteValutazione = (RemoteValutazione) UnicastRemoteObject.exportObject(registry.lookup("Valutazione"),  0);
            } catch (RemoteException | NotBoundException e) {
                System.err.println("Impossibile connettersi al server RMI all'indirizzo " + rmiHost
                        + ". Provo a connettermi in locale...");
                rmiHost = "localhost";
                System.err.println(e.getMessage());
            }
        }

        try {
            Registry registry = LocateRegistry.getRegistry(rmiHost, Registry.REGISTRY_PORT);
            remoteUtente = (RemoteUtente) registry.lookup("Utente");
            remoteCanzone = (RemoteCanzone) registry.lookup("Canzone");
            remotePlaylist = (RemotePlaylist) registry.lookup("Playlist");
            remoteValutazione = (RemoteValutazione) registry.lookup("Valutazione");
        } catch (RemoteException | NotBoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Metodo per ottenere l'istanza della classe (Singleton).
     * 
     * @return istanza della classe.
     */
    public static synchronized RemoteManager getInstance() {
        if (instance == null)
            instance = new RemoteManager();
        return instance;
    }

    /**
     * Metodo per ottenere il riferimento all'oggetto remoto Utente.
     * 
     * @return riferimento all'oggetto remoto Utente.
     */
    public RemoteUtente getRemoteUtente() {
        return remoteUtente;
    }

    /**
     * Metodo per ottenere il riferimento all'oggetto remoto Canzone.
     * 
     * @return riferimento all'oggetto remoto Canzone.
     */
    public RemoteCanzone getRemoteCanzone() {
        return remoteCanzone;
    }

    /**
     * Metodo per ottenere il riferimento all'oggetto remoto Playlist.
     * 
     * @return riferimento all'oggetto remoto Playlist.
     */
    public RemotePlaylist getRemotePlaylist() {
        return remotePlaylist;
    }

    /**
     * Metodo per ottenere il riferimento all'oggetto remoto Valutazione.
     * 
     * @return riferimento all'oggetto remoto Valutazione.
     */
    public RemoteValutazione getRemoteValutazione() {
        return remoteValutazione;
    }
}
