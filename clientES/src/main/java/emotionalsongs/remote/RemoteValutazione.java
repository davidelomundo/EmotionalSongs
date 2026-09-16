package emotionalsongs.remote;

import java.rmi.*;

import emotionalsongs.model.Valutazione;

/**
 * Remote interface for {@link Valutazione} operations.
 * Extends {@code Remote} to enable RMI communication between client and server.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
 */
public interface RemoteValutazione extends Remote {
    /**
    * Returns the aggregated emotion counts for a song.
     *
    * @param idCanzone the song ID.
    * @return an integer array containing the emotion totals.
    * @throws RemoteException if a remote communication error occurs.
     */
    public int[] getContEmozioni(String idCanzone) throws RemoteException;
}
