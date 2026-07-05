package emotionalsongs.model;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

import emotionalsongs.remote.RemoteCanzone;
import emotionalsongs.util.RemoteManager;

/**
 * Classe che definisce e modella l'oggetto Canzone.
 * 
 * Implementa {@code Serializable} per permettere la serializzazione e la
 * trasmissione dell'oggetto tra client e server.
 * Implementa l'interfaccia {@link RemoteCanzone} per permettere di chiamare i
 * metodi remoti.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class Canzone implements Serializable, RemoteCanzone {
    // Attributi
    private static final long serialVersionUID = 1L;
    private String ID;
    private String titolo;
    private Date data;
    private int durata;

    /**
     * Costruttore per la creazione di un oggetto {@code Canzone} senza parametri.
     * 
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public Canzone() throws RemoteException {
        super();
    }

    /**
     * Costruttore per la creazione di un oggetto {@code Canzone} parametrizzato.
     * 
     * @param ID     ID della canzone.
     * @param titolo titolo della canzone.
     * @param data   data di pubblicazione della canzone.
     * @param durata durata della canzone (in millisecondi).
     */
    public Canzone(String ID, String titolo, int durata, Date data) {
        this.ID = ID;
        this.titolo = titolo;
        this.data = data;
        this.durata = durata;
    }

    /**
     * Restituisce l'ID della canzone.
     * 
     * @return ID della canzone.
     */
    public String getID() {
        return this.ID;
    }

    /**
     * Restituisce il titolo della canzone.
     * 
     * @return titolo della canzone.
     */
    public String getTitolo() {
        return this.titolo;
    }

    /**
     * Restituisce la data di pubblicazione della canzone.
     * 
     * @return data di pubblicazione della canzone (in formato dd MMMM yyyy).
     */
    public String getData() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", Locale.ITALY);
        return sdf.format(this.data);
    }

    /**
     * Restituisce la durata della canzone.
     * 
     * @return durata della canzone (in formato mm:ss).
     */
    public String getDurata() {
        int durataSecondi = this.durata / 1000; // Converti i millisecondi in secondi
        int minuti = durataSecondi / 60;
        int secondi = durataSecondi % 60;

        // Formatta i minuti e i secondi come stringhe a due cifre
        String formatoMinuti = String.format("%02d", minuti);
        String formatoSecondi = String.format("%02d", secondi);

        return formatoMinuti + ":" + formatoSecondi;
    }

    /**
     * Restituisce le canzoni per offset e limit.
     * 
     * @return restituisce un oggetti di tipo Canzone se l'ID è presente nel
     *         dataset, altrimenti restituisce null.
     * @param offset offset per la paginazione.
     * @param limit  limit per la paginazione.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public ArrayList<Canzone> cercaBranoMusicale(int offset, int limit) throws RemoteException {
        return RemoteManager.getInstance().getRemoteCanzone().cercaBranoMusicale(offset, limit);
    }

    /**
     * Effettua una ricerca delle canzoni in base al titolo. Restituisce un elenco
     * di
     * massimo 50 canzoni
     * il cui titolo corrisponde parzialmente o completamente al titolo fornito.
     *
     * @param titolo Il titolo della canzone da cercare (in formato parziale o
     *               completo).
     * @param offset offset per la paginazione.
     * @param limit  limit per la paginazione.
     * @return lista contenente le canzoni il cui titolo soddisfa i criteri
     *         di ricerca.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public ArrayList<Canzone> cercaBranoMusicale(String titolo, int offset, int limit) throws RemoteException {
        return RemoteManager.getInstance().getRemoteCanzone().cercaBranoMusicale(titolo, offset, limit);
    }

    /**
     * Effettua una ricerca delle canzoni in base al nome dell'autore e all'anno di
     * pubblicazione.
     * Restituisce un elenco di massimo 50 canzoni corrispondenti ai criteri di
     * ricerca.
     *
     * @param nome   nome dell'autore da cercare (in formato parziale o completo).
     * @param anno   data di pubblicazione delle canzoni da cercare.
     * @param offset offset per la paginazione.
     * @param limit  limit per la paginazione.
     * 
     * @return ArrayList di Canzone contenente le canzoni che soddisfano i criteri
     *         di ricerca.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public ArrayList<Canzone> cercaBranoMusicale(String nome, int anno, int offset, int limit) throws RemoteException {
        return RemoteManager.getInstance().getRemoteCanzone().cercaBranoMusicale(nome, anno, offset, limit);
    }

    /**
     * Restituisce la lista di Valutazioni associate alla canzone.
     * 
     * @return lista di valutazioni.
     * @param idCanzone id corrispondente alla canzone di cui si vogliono ottenere
     *                  le valutazioni associate.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public ArrayList<Valutazione> visualizzaEmozioneBrano(String idCanzone) throws RemoteException {
        return RemoteManager.getInstance().getRemoteCanzone().visualizzaEmozioneBrano(idCanzone);
    }

    /**
     * Restituisce la lista di autori associati alla canzone.
     * 
     * @param idCanzone id corrispondente alla canzone di cui si vogliono ottenere
     *                  gli autori associati.
     * @return lista di autori.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public ArrayList<Autore> getAutori(String idCanzone) throws RemoteException {
        return RemoteManager.getInstance().getRemoteCanzone().getAutori(idCanzone);
    }

    /**
     * Aggiunge/aggiorna le emozioni su database con quelle inserite nel programma,
     * ma solo se la canzone è presente in almeno una playlist.
     * 
     * @param valutazione ArrayList di Valutazioni da inserire/aggiornare su
     *                    database.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public String inserisciEmozioniBrano(Valutazione valutazione) throws RemoteException {
        return RemoteManager.getInstance().getRemoteCanzone().inserisciEmozioniBrano(valutazione);
    }

    /**
     * Override del metodo toString per la definizione di una {@code String}
     * contente tutti i campi di una Canzone.
     * 
     * @return {@code String} contenente tutti i campi di una Canzone.
     */
    @Override
    public String toString() {
        return "ID: " + this.ID + "\nTitolo: " + this.titolo + "\nAnno: " + this.data + "\nAutore/i: " + this.durata
                + "\n\n";
    }
}
