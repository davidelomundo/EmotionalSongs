package emotionalsongs;

import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.concurrent.CountDownLatch;

import emotionalsongs.model.*;
import emotionalsongs.util.DatabaseManager;

/**
 * Main entry point for the server. It initializes the database and exposes the
 * remote services through the RMI registry.
 * 
 * Estende l'inferfaccia {@code UnicastRemoteObject} per lasciare che il server
 * possa essere raggiunto da client remoti.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
 */
public class EmotionalSongs extends UnicastRemoteObject {

    private static final int UTENTE_PORT = 1100;
    private static final int CANZONE_PORT = 1101;
    private static final int PLAYLIST_PORT = 1102;
    private static final int VALUTAZIONE_PORT = 1103;

	private static Utente pUser = null;
	private static Canzone pSong = null;
	private static Playlist pPlaylist = null;
	private static Valutazione pValues = null;

    /**
     * Creates the server application.
     *
     * @throws RemoteException if a remote communication error occurs.
     */
    protected EmotionalSongs() throws RemoteException {
        super();
    }

    /**
     * Starts the server process.
     *
     * @param args command-line arguments.
     * @throws SQLException if database initialization fails.
     * @throws RemoteException if RMI initialization fails.
     */
    public static void main(String[] args) throws SQLException, RemoteException {
        System.setProperty("java.rmi.server.hostname",
                System.getenv().getOrDefault("RMI_HOSTNAME", "localhost"));
        DatabaseManager.initialize();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                DatabaseManager.shutdown();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }));

        try {
            Registry registry = LocateRegistry.createRegistry(Registry.REGISTRY_PORT);
            pUser = new Utente();
            pSong = new Canzone();
            pPlaylist = new Playlist();
            pValues = new Valutazione();

            registry.rebind("Utente", bindRemote(pUser, UTENTE_PORT));
            registry.rebind("Canzone", bindRemote(pSong, CANZONE_PORT));
            registry.rebind("Playlist", bindRemote(pPlaylist, PLAYLIST_PORT));
            registry.rebind("Valutazione", bindRemote(pValues, VALUTAZIONE_PORT));

            System.out.println("Server RMI in attesa di richieste...");
            new CountDownLatch(1).await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static Remote bindRemote(Remote remote, int port) throws RemoteException {
        return (Remote) UnicastRemoteObject.exportObject(remote, port);
    }
}
