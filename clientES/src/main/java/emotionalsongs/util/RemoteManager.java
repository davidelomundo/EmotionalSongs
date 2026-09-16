package emotionalsongs.util;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

import io.github.cdimascio.dotenv.Dotenv;
import emotionalsongs.remote.*;

/**
 * Resolves the remote RMI services used by the client.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
 */
public class RemoteManager {
    private static RemoteManager instance = null;

    private RemoteUtente remoteUtente;
    private RemoteCanzone remoteCanzone;
    private RemotePlaylist remotePlaylist;
    private RemoteValutazione remoteValutazione;

    private RemoteManager() {
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().filename("config.env").load();
        String configuredHost = resolveHost(dotenv);

        try {
            connect(configuredHost);
        } catch (RemoteException | NotBoundException firstFailure) {
            if (!"localhost".equals(configuredHost)) {
                System.err.println("Unable to connect to the RMI server at " + configuredHost
                        + ". Falling back to localhost.");
                try {
                    connect("localhost");
                    return;
                } catch (RemoteException | NotBoundException fallbackFailure) {
                    throw new IllegalStateException("Unable to connect to the RMI server.", fallbackFailure);
                }
            }

            throw new IllegalStateException("Unable to connect to the RMI server.", firstFailure);
        }
    }

    public static synchronized RemoteManager getInstance() {
        if (instance == null)
            instance = new RemoteManager();
        return instance;
    }

    public RemoteUtente getRemoteUtente() {
        return remoteUtente;
    }

    public RemoteCanzone getRemoteCanzone() {
        return remoteCanzone;
    }

    public RemotePlaylist getRemotePlaylist() {
        return remotePlaylist;
    }

    public RemoteValutazione getRemoteValutazione() {
        return remoteValutazione;
    }

    private void connect(String host) throws RemoteException, NotBoundException {
        Registry registry = LocateRegistry.getRegistry(host, Registry.REGISTRY_PORT);
        remoteUtente = (RemoteUtente) registry.lookup("Utente");
        remoteCanzone = (RemoteCanzone) registry.lookup("Canzone");
        remotePlaylist = (RemotePlaylist) registry.lookup("Playlist");
        remoteValutazione = (RemoteValutazione) registry.lookup("Valutazione");
    }

    private String resolveHost(Dotenv dotenv) {
        String host = System.getenv("RMI_HOST");

        if (host == null || host.isBlank()) {
            host = dotenv.get("RMI_HOST");
        }

        return host == null || host.isBlank() ? "localhost" : host;
    }
}
