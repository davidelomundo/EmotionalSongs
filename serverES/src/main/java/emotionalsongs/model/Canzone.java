package emotionalsongs.model;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

import emotionalsongs.model.Valutazione.Emozione;
import emotionalsongs.remote.RemoteCanzone;
import emotionalsongs.util.DatabaseManager;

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
     * @param offset offset per la paginazione.
     * @param limit  limit per la paginazione.
     * @return lista contenente le canzoni.
     */
    public ArrayList<Canzone> cercaBranoMusicale(int offset, int limit) {
        ArrayList<Canzone> canzoni = new ArrayList<Canzone>();
        String query = "SELECT * FROM canzoni LIMIT ? OFFSET ?;";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, limit);
            preparedStatement.setInt(2, offset);
            ResultSet resultSet = preparedStatement.executeQuery();

            // Gestione del risultato della query e altre operazioni
            while (resultSet.next()) {
                String ID = resultSet.getString("id");
                String titolo = resultSet.getString("titolo");
                int durata = resultSet.getInt("durata");
                Date data = resultSet.getDate("data");

                Canzone canzone = new Canzone(ID, titolo, durata, data);
                canzoni.add(canzone);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return canzoni;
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
     */
    public ArrayList<Canzone> cercaBranoMusicale(String titolo, int offset, int limit) {
        ArrayList<Canzone> canzoni = new ArrayList<Canzone>();
        String query = "SELECT * FROM canzoni WHERE titolo LIKE ? LIMIT ? OFFSET ?;";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, "%" + titolo + "%");
            preparedStatement.setInt(2, limit);
            preparedStatement.setInt(3, offset);
            ResultSet resultSet = preparedStatement.executeQuery();

            // Gestione del risultato della query e altre operazioni
            while (resultSet.next()) {
                String ID = resultSet.getString("id");
                String title = resultSet.getString("titolo");
                int durata = resultSet.getInt("durata");
                Date data = resultSet.getDate("data");

                Canzone canzone = new Canzone(ID, title, durata, data);
                canzoni.add(canzone);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return canzoni;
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
     * @return ArrayList di Canzone contenente le canzoni che soddisfano i criteri
     *         di ricerca.
     */
    public ArrayList<Canzone> cercaBranoMusicale(String nome, int anno, int offset, int limit) {
        ArrayList<Canzone> canzoni = new ArrayList<Canzone>();
        String query = "SELECT canzoni.* FROM canzoni JOIN realizza ON canzoni.id = realizza.idcanzone JOIN autori ON realizza.idautore = autori.id WHERE autori.nome LIKE ? AND EXTRACT(YEAR FROM canzoni.data) = ? LIMIT ? OFFSET ?;";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, "%" + nome + "%");
            preparedStatement.setInt(2, anno);
            preparedStatement.setInt(3, limit);
            preparedStatement.setInt(4, offset);
            ResultSet resultSet = preparedStatement.executeQuery();

            // Gestione del risultato della query e altre operazioni
            while (resultSet.next()) {
                String ID = resultSet.getString("id");
                String titolo = resultSet.getString("titolo");
                int durata = resultSet.getInt("durata");
                Date dataPubblicazione = resultSet.getDate("data");

                Canzone canzone = new Canzone(ID, titolo, durata, dataPubblicazione);
                canzoni.add(canzone);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return canzoni;
    }

    /**
     * Restituisce la lista di Valutazioni associate alla canzone.
     * 
     * @param idCanzone id corrispondente alla canzone di cui si vogliono ottenere
     *                  le valutazioni associate.
     * @return lista di valutazioni.
     */
    public ArrayList<Valutazione> visualizzaEmozioneBrano(String idCanzone) {
        ArrayList<Valutazione> valutazioni = new ArrayList<Valutazione>();
        String query = "SELECT * FROM valutazioni WHERE idcanzone = ?;";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, idCanzone);
            ResultSet resultSet = preparedStatement.executeQuery();

            // Gestione del risultato della query e altre operazioni
            while (resultSet.next()) {
                int voto = resultSet.getInt("voto");
                String commento = resultSet.getString("commento");
                Emozione emozione = Emozione.valueOf(resultSet.getString("emozione"));
                String username = resultSet.getString("username");

                Valutazione valutazione = new Valutazione(voto, commento, emozione, idCanzone, username);
                valutazioni.add(valutazione);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return valutazioni;
    }

    /**
     * Restituisce la lista di autori associati alla canzone.
     * 
     * @param idCanzone id corrispondente alla canzone di cui si vogliono ottenere
     *                  gli autori associati.
     * @return lista di autori.
     */
    public ArrayList<Autore> getAutori(String idCanzone) {
        ArrayList<Autore> autori = new ArrayList<Autore>();
        String query = "SELECT autori.* FROM autori, realizza WHERE idcanzone = ? AND autori.id = realizza.idautore";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);) {

            preparedStatement.setString(1, idCanzone);
            ResultSet resultSet = preparedStatement.executeQuery();

            // Gestione del risultato della query e altre operazioni
            while (resultSet.next()) {
                String id = resultSet.getString("id");
                String nome = resultSet.getString("nome");

                Autore autore = new Autore(id, nome);
                autori.add(autore);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return autori;
    }

    /**
     * Aggiunge/aggiorna le emozioni su database con quelle inserite nel programma,
     * ma solo se la canzone è presente in almeno una playlist.
     * 
     * @param valutazione lista di valutazioni da inserire/aggiornare su
     *                    database.
     */
    public String inserisciEmozioniBrano(Valutazione valutazione) {
        String playlistQuery = "SELECT COUNT(*) FROM appartiene WHERE idcanzone = ? AND idplaylist IN (SELECT id FROM playlist WHERE username = ?);";
        String emozioneQuery = "INSERT INTO valutazioni (username, idcanzone, emozione, commento, voto) VALUES (?, ?, ?, ?, ?) ON CONFLICT (username, idcanzone, emozione) DO UPDATE SET commento = EXCLUDED.commento, voto = EXCLUDED.voto;";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement playlistStatement = connection.prepareStatement(playlistQuery);
                PreparedStatement emozioneStatement = connection.prepareStatement(emozioneQuery)) {

            playlistStatement.setString(1, valutazione.getIDCanzone());
            playlistStatement.setString(2, valutazione.getUsername());
            ResultSet resultSet = playlistStatement.executeQuery();

            if (resultSet.next() && resultSet.getInt(1) > 0) {
                emozioneStatement.setString(1, valutazione.getUsername());
                emozioneStatement.setString(2, valutazione.getIDCanzone());
                emozioneStatement.setString(3, valutazione.getEmozione().toString());
                emozioneStatement.setString(4, valutazione.getCommento());
                emozioneStatement.setInt(5, valutazione.getVoto());
                emozioneStatement.executeUpdate();
            } else {
                return "Inserisci la canzone in una playlist.";
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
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
