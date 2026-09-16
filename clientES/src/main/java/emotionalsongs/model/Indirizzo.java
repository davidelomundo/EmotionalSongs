package emotionalsongs.model;

import java.io.Serializable;

/**
 * Represents an address as a data container.
 * 
 * Implements {@code Serializable} so the object can be serialized and sent
 * between client and server.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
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
    * Creates a parameterized {@code Indirizzo} instance.
    * 
    * @param via       the street name.
    * @param civico    the street number.
    * @param cap       the ZIP code.
    * @param comune    the city.
    * @param provincia the province code.
    * 
    * @throws IllegalArgumentException if the provided parameters are invalid.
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
    * Returns the street name.
    * 
    * @return the street name.
     */
    public String getVia() {
        return this.via;
    }

    /**
    * Returns the street number.
    * 
    * @return the street number.
     */
    public int getCivico() {
        return this.civico;
    }

    /**
    * Returns the ZIP code.
    * 
    * @return the ZIP code.
     */
    public String getCap() {
        return this.cap;
    }

    /**
    * Returns the city.
    * 
    * @return the city.
     */
    public String getComune() {
        return this.comune;
    }

    /**
    * Returns the province code.
    * 
    * @return the province code.
     */
    public String getProvincia() {
        return this.provincia;
    }

    /**
    * Returns a {@code String} containing all address data.
    * 
    * @return a {@code String} containing all address data.
     */
    @Override
    public String toString() {
        return via + ", " + civico + ", " + cap + ", " + comune + ", " + provincia;
    }
}