package emotionalsongs.model;

import java.io.Serializable;

/**
 * Represents a song author.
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
public class Autore implements Serializable {
    // Attributi
    private static final long serialVersionUID = 1L;
    private String ID;
    private String nome;

    /**
    * Creates a parameterized {@code Autore} instance.
    * 
    * @param ID   the author ID.
    * @param nome the author name.
     */
    public Autore(String ID, String nome) {
        this.ID = ID;
        this.nome = nome;
    }

    /**
    * Returns the author ID.
    * 
    * @return the author ID.
     */
    public String getID() {
        return this.ID;
    }

    /**
    * Returns the author name.
    * 
    * @return the author name.
     */
    public String getNome() {
        return this.nome;
    }

    /**
    * Returns a {@code String} containing all author data.
    * 
    * @return a {@code String} containing all author data.
     */
    @Override
    public String toString() {
        return ID + ", " + nome;
    }
}
