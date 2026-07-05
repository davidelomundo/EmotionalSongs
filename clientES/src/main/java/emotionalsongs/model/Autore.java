package emotionalsongs.model;

import java.io.Serializable;

/**
 * La classe Autore modella il concetto di autore di una canzone.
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
public class Autore implements Serializable {
    // Attributi
    private static final long serialVersionUID = 1L;
    private String ID;
    private String nome;

    /**
     * Costruttore per la creazione di un oggetto {@code Autore} parametrizzato.
     * 
     * @param ID   ID dell'autore.
     * @param nome nome dell'autore.
     */
    public Autore(String ID, String nome) {
        this.ID = ID;
        this.nome = nome;
    }

    /**
     * Restituisce l'ID dell'autore.
     * 
     * @return ID dell'autore.
     */
    public String getID() {
        return this.ID;
    }

    /**
     * Restituisce il nome dell'autore.
     * 
     * @return nome dell'autore.
     */
    public String getNome() {
        return this.nome;
    }

    /**
     * Override del metodo toString per la definizione di una {@code String}
     * contente tutti i dati dell'autore.
     * 
     * @return {@code String} contenente tutti i dati dell’indirizzo.
     */
    @Override
    public String toString() {
        return ID + ", " + nome;
    }
}
