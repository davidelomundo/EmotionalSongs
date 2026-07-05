package emotionalsongs.model;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.util.ArrayList;

import emotionalsongs.remote.RemoteUtente;
import emotionalsongs.util.RemoteManager;

/**
 * La classe Utente definisce l’oggetto Utente con tutte le sue informazioni
 * personali e le relative operazioni.
 * 
 * Implementa {@code Serializable} per permettere la serializzazione e la
 * trasmissione dell'oggetto tra client e server.
 * Implementa l'interfaccia {@link RemoteUtente} per permettere di chiamare i
 * metodi remoti.
 * 
 * @see Indirizzo
 * @see Serializable
 * @see RemoteUtente
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class Utente implements Serializable, RemoteUtente {
    // Attributi
    private static final long serialVersionUID = 1L;
    private String nome;
    private String cognome;
    private String codFiscale;
    private Indirizzo indirizzo;
    private String email;
    private String password;
    private String username;

    /**
     * Costruttore per la creazione di un oggetto {@code Utente} senza parametri.
     * 
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public Utente() throws RemoteException {
        super();
    }

    /**
     * Costruttore per la creazione di un oggetto {@code Utente} parametrizzato.
     * 
     * @param nome       nome dell'utente.
     * @param cognome    cognome dell'utente.
     * @param codFiscale codice fiscale dell'utente.
     * @param indirizzo  indirizzo dell'utente.
     * @param email      email dell'utente.
     * @param password   password dell'utente.
     * @param username   username dell'utente.
     * 
     * @throws IllegalArgumentException nel caso in cui i parametri non siano
     *                                  validi.
     */
    public Utente(String nome, String cognome, String codFiscale, Indirizzo indirizzo,
        String email, String password, String username) throws IllegalArgumentException {
    // Controlli vari
    if (nome == null || cognome == null || codFiscale == null || indirizzo == null
        || email == null || password == null || username == null) 
        throw new IllegalArgumentException("Compilare tutti i campi");
    if (nome.equals("") || cognome.equals("") || codFiscale.equals("") || email.equals("")
        || password.equals("") || username.equals(""))
        throw new IllegalArgumentException("Parametri vuoti non ammessi");
    if (!codFiscale.matches("^[A-Z]{6}\\d{2}[A-Z]\\d{2}[A-Z]\\d{3}[A-Z]$"))
        throw new IllegalArgumentException("Codice fiscale non valido");
    if (!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$"))
        throw new IllegalArgumentException("Email non valida");
    if(username.length() < 4)
        throw new IllegalArgumentException("Username troppo corto (minimo 4 caratteri)");
    if (password.length() < 8)
        throw new IllegalArgumentException("Password troppo corta (minimo 8 caratteri)");
   
    this.nome = nome;
    this.cognome = cognome;
    this.codFiscale = codFiscale;
    this.indirizzo = indirizzo;
    this.email = email;
    this.password = password;
    this.username = username;
    }

    /**
     * Restituisce il nome dell'utente.
     * 
     * @return nome dell'utente.
     */
    public String getNome() {
        return this.nome;
    }

    /**
     * Restituisce il cognome dell'utente.
     * 
     * @return cognome dell'utente.
     */
    public String getCognome() {
        return this.cognome;
    }

    /**
     * Restituisce il codice fiscale dell'utente.
     * 
     * @return codice fiscale dell'utente.
     */
    public String getCodFiscale() {
        return this.codFiscale;
    }

    /**
     * Restituisce l'indirizzo dell'utente.
     * 
     * @return indirizzo dell'utente.
     */
    public Indirizzo getIndirizzo() {
        return this.indirizzo;
    }

    /**
     * Restituisce l'email dell'utente.
     * 
     * @return email dell'utente.
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * Restituisce la password dell'utente.
     * 
     * @return password dell'utente.
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * Restituisce l'username dell'utente.
     * 
     * @return username dell'utente.
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Registra un nuovo utente nel database se l'username non è già in uso.
     * 
     * @return restituzione di eventuali messaggi di errore.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public String Registrazione(Utente utente) throws RemoteException {
        return RemoteManager.getInstance().getRemoteUtente().Registrazione(utente);
    }

    /**
     * Effettua il login di un utente nel database attraverso l'username e la
     * password.
     * 
     * @param username username dell'utente.
     * @param password password dell'utente.
     * @return oggetto di tipo Utente se l'autenticazione è avvenuta con successo,
     *         altrimenti null.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public Utente login(String username, String password) throws RemoteException {
       return RemoteManager.getInstance().getRemoteUtente().login(username, password);
    }

    /**
     * Ricerca le playlist associate a un dato utente.
     * 
     * @param username username dell'utente.
     * @return lista di Playlist associate all'utente.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public ArrayList<Playlist> getPlaylist(String username) throws RemoteException {
        return RemoteManager.getInstance().getRemoteUtente().getPlaylist(username);
    }

    /**
     * Aggiorna i campi dell'utente identificato dall'username con i nuovi dati.
     * 
     * @param utente utente da modificare con i nuovi dati.
     * @return restituzione di eventuali messaggi di errore.
     * @throws RemoteException errore nella comunicazione tra client e server.
     */
    public String update(Utente utente) throws RemoteException {
        return RemoteManager.getInstance().getRemoteUtente().update(utente);
    }

    /**
     * Override del metodo toString per la definizione di una {@code String}
     * contente tutti i campi di Utente.
     * 
     * @return {@code String} contenente tutti i dati dell'utente.
     */
    @Override
    public String toString() {
        return "nome: " + this.nome + ", cognome: " + this.cognome
                + ", codFiscale: " + this.codFiscale + ", indirizzo: " + this.indirizzo
                + ", email: " + this.email + ", password: " + this.password + ", username: "
                + this.username;
    }
}