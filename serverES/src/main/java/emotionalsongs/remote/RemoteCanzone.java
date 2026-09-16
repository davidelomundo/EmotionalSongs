package emotionalsongs.remote;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

import emotionalsongs.model.Autore;
import emotionalsongs.model.Canzone;
import emotionalsongs.model.Valutazione;

/**
 * Remote interface for {@link Canzone} operations.
 * Extends {@code Remote} to enable RMI communication between client and server.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
 */
public interface RemoteCanzone extends Remote {
     /**
     * Retrieves songs from the database using pagination.
     * 
     * @param offset the query offset.
     * @param limit  the query limit.
     * @return the songs returned by the query.
     * @throws RemoteException if a remote communication error occurs.
      */
     public ArrayList<Canzone> cercaBranoMusicale(int offset, int limit) throws RemoteException;

     /**
     * Searches songs by title.
     *
     * @param nome the song title to search for, partial or complete.
     * @param offset the pagination offset.
     * @param limit  the pagination limit.
     * @return the songs that match the search criteria.
     * @throws RemoteException if a remote communication error occurs.
      */
     public ArrayList<Canzone> cercaBranoMusicale(String nome, int offset, int limit) throws RemoteException;

     /**
     * Searches songs by author name and publication year.
     *
     * @param nome the author name to search for, partial or complete.
     * @param anno the publication year to search for.
     * @param offset the pagination offset.
     * @param limit  the pagination limit.
     * @return the songs that match the search criteria.
     * @throws RemoteException if a remote communication error occurs.
      */
     public ArrayList<Canzone> cercaBranoMusicale(String nome, int anno, int offset, int limit) throws RemoteException;

     /**
     * Returns the ratings associated with a song.
     * 
     * @param idCanzone the song ID.
     * @return the ratings associated with the song.
     * @throws RemoteException if a remote communication error occurs.
      */
     public ArrayList<Valutazione> visualizzaEmozioneBrano(String idCanzone) throws RemoteException;

     /**
     * Returns the authors associated with a song.
     * 
     * @param idCanzone the song ID.
     * @return the authors associated with the song.
     * @throws RemoteException if a remote communication error occurs.
      */
     public ArrayList<Autore> getAutori(String idCanzone) throws RemoteException;

     /**
     * Inserts or updates song ratings in the database.
     * 
     * @param valutazione the rating to insert or update.
     * @return a confirmation string when the operation succeeds.
     * @throws RemoteException if a remote communication error occurs.
      */
     public String inserisciEmozioniBrano(Valutazione valutazione) throws RemoteException;
}
