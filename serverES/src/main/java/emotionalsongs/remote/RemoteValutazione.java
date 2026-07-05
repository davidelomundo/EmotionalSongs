package emotionalsongs.remote;

import java.rmi.*;

import emotionalsongs.model.Valutazione;

/**
 * Interfaccia remota per le operazioni di {@link Valutazione}.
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
public interface RemoteValutazione extends Remote {
    /**
     * Restituisce un array di interi con la somma delle diverse emozioni registrate
     * da una canzone.
     *
     * @param idCanzone id della canzone di cui si vogliono conoscere le emozioni.
     * @return array di interi con la somma delle emozioni.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public int[] getContEmozioni(String idCanzone) throws RemoteException;
}
