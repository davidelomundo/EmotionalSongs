package emotionalsongs.remote;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;

import emotionalsongs.model.Autore;
import emotionalsongs.model.Canzone;
import emotionalsongs.model.Valutazione;

/**
 * Interfaccia remota per le operazioni di {@link Canzone}.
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
public interface RemoteCanzone extends Remote {
     /**
      * Cerca le canzoni nel database e e le restituisce partendo da un offset e
      * limitando il numero di risultati.
      * 
      * @param offset offset della query.
      * @param limit  limite della query.
      * @return lista contenente le canzoni.
      * @throws RemoteException errore nella comunicazione tra client e server.
      */
     public ArrayList<Canzone> cercaBranoMusicale(int offset, int limit) throws RemoteException;

     /**
      * Effettua una ricerca delle canzoni in base al nome. Restituisce un elenco di
      * massimo 50 canzoni il cui nome corrisponde parzialmente o completamente al
      * nome fornito.
      *
      * @param nome   Il nome della canzone da cercare (in formato parziale o
      *               completo).
      * @param offset offset per la paginazione.
      * @param limit  limit per la paginazione.
      * @return lista di canzoni che corrispondono ai criteri di ricerca.
      * @throws RemoteException errore nella comunicazione tra client e server.
      */
     public ArrayList<Canzone> cercaBranoMusicale(String nome, int offset, int limit) throws RemoteException;

     /**
      * Effettua una ricerca delle canzoni in base al nome dell'autore e all'anno di
      * pubblicazione. Restituisce un elenco di massimo 50 canzoni corrispondenti ai
      * criteri di
      * ricerca.
      *
      * @param nome   nome dell'autore da cercare (in formato parziale o completo).
      * @param anno   data di pubblicazione delle canzoni da cercare.
      * @param offset offset per la paginazione.
      * @param limit  limit per la paginazione.
      * @return lista di canzoni che corrispondono ai criteri di ricerca.
      * @throws RemoteException errore nella comunicazione tra client e server.
      */
     public ArrayList<Canzone> cercaBranoMusicale(String nome, int anno, int offset, int limit) throws RemoteException;

     /**
      * Restituisce la lista di Valutazioni associate alla canzone identificata
      * dall'id della canzone passato come parametro.
      * 
      * @param idCanzone id corrispondente alla canzone di cui si vogliono ottenere
      *                  le emozioni associate.
      * @return lista di valutazioni associate alla canzone.
      * @throws RemoteException errore nella comunicazione tra client e server.
      */
     public ArrayList<Valutazione> visualizzaEmozioneBrano(String idCanzone) throws RemoteException;

     /**
      * Restituisce una lista di autori associati alla canzone identificata dall'id
      * passato come parametro.
      * 
      * @param idCanzone id corrispondente alla canzone di cui si vogliono ottenere
      *                  gli autori associati.
      * @return lista di autori associati alla canzone.
      * @throws RemoteException errore nella comunicazione tra client e server.
      */
     public ArrayList<Autore> getAutori(String idCanzone) throws RemoteException;

     /**
      * La procedura addEmozione aggiunge/aggiorna le emozioni su database con quelle
      * inserite nel programma.
      * 
      * @param valutazione lista di valutazioni da inserire/aggiornare su
      *                    database.
      * @return Stringa di conferma dell'avvenuto inserimento/aggiornamento.
      * @throws RemoteException errore nella comunicazione tra client e server.
      */
     public String inserisciEmozioniBrano(Valutazione valutazione) throws RemoteException;
}
