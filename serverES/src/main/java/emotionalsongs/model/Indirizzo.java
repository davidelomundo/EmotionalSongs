package emotionalsongs.model;

import java.io.Serializable;

/**
 * La classe Indirizzo modella il concetto di indirizzo come contenitore di dati
 * relativi ad un indirizzo.
 * 
 * Implementa {@code Serializable} per permettere la serializzazione e la
 * trasmissione dell'oggetto tra client e server.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class Indirizzo implements Serializable {
    // Attributi
    private static final long serialVersionUID = 1L;
    protected String via;
    protected int civico;
    protected String cap;
    protected String comune;
    protected String provincia;

    /**
     * Costruttore per la creazione di un oggetto {@code Indirizzo} parametrizzato.
     * 
     * @param via       via dell’indirizzo.
     * @param civico    numero civico dell’indirizzo.
     * @param cap       CAP dell’indirizzo.
     * @param comune    comune dell’indirizzo.
     * @param provincia provincia dell’indirizzo (sigla).
     * 
     * @throws IllegalArgumentException nel caso in cui i parametri non siano
     *                                  validi.
     */
    public Indirizzo(String via, int civico, String cap, String comune, String provincia)
            throws IllegalArgumentException {
        if (via == null || cap == null || comune == null || provincia == null)
            throw new IllegalArgumentException("Compilare tutti i campi");
        if (via.equals("") || cap.equals("") || comune.equals("") || provincia.equals(""))
            throw new IllegalArgumentException("Parametri vuoti non ammessi");
        if (civico <= 0)
            throw new IllegalArgumentException("Il numero civico deve essere maggiore di 0");
        if (cap.length() != 5)
            throw new IllegalArgumentException("Il CAP deve essere di 5 cifre");
        if (provincia.length() != 2)
            throw new IllegalArgumentException("La provincia deve essere di 2 lettere");

        this.via = via;
        this.civico = civico;
        this.cap = cap;
        this.comune = comune;
        this.provincia = provincia;
    }

    /**
     * Restituisce la via dell’indirizzo.
     * 
     * @return via dell’indirizzo.
     */
    public String getVia() {
        return this.via;
    }

    /**
     * Restituisce il numero civico dell’indirizzo.
     * 
     * @return numero civico dell’indirizzo.
     */
    public int getCivico() {
        return this.civico;
    }

    /**
     * Restituisce il CAP dell’indirizzo.
     * 
     * @return CAP dell’indirizzo.
     */
    public String getCap() {
        return this.cap;
    }

    /**
     * Restituisce il comune dell’indirizzo.
     * 
     * @return comune dell’indirizzo.
     */
    public String getComune() {
        return this.comune;
    }

    /**
     * Restituisce la provincia dell’indirizzo (sigla).
     * 
     * @return provincia dell’indirizzo.
     */
    public String getProvincia() {
        return this.provincia;
    }

    /**
     * Override del metodo toString per la definizione di una {@code String}
     * contente tutti i dati di Indirizzo.
     * 
     * @return {@code String} contenente tutti i dati dell’indirizzo.
     */
    @Override
    public String toString() {
        return via + ", " + civico + ", " + cap + ", " + comune + ", " + provincia;
    }
}