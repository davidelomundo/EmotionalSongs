package emotionalsongs.model;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.sql.*;
import java.util.ArrayList;
import org.mindrot.jbcrypt.BCrypt;

import emotionalsongs.remote.RemoteUtente;
import emotionalsongs.util.DatabaseManager;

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
     */
    public String Registrazione(Utente utente) {
        String queryExistUsername = "SELECT * FROM utentiregistrati WHERE username = ?";
        String queryExistEmail = "SELECT * FROM utentiregistrati WHERE email = ?";
        String queryInsert = "INSERT INTO utentiregistrati (nome, cognome, codfisc, via, civico, cap, comune, provincia, email, password, username) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseManager.getConnection()) {
            // Verifica se l'username è già utilizzato
            try (PreparedStatement preparedStatement = connection.prepareStatement(queryExistUsername)) {
                preparedStatement.setString(1, utente.username);
                ResultSet resultSet = preparedStatement.executeQuery();
                if (resultSet.next()) {
                    return "Username già utilizzato.";
                }
            }

            // verifica se l'email è già utilizzata
            try (PreparedStatement preparedStatement = connection.prepareStatement(queryExistEmail)) {
                preparedStatement.setString(1, utente.email);
                ResultSet resultSet = preparedStatement.executeQuery();
                if (resultSet.next()) {
                    return "Email già utilizzata.";
                }
            }

            // Eseguire l'operazione di registrazione
            try {
                PreparedStatement preparedStatement = connection.prepareStatement(queryInsert);
                preparedStatement.setString(1, utente.nome);
                preparedStatement.setString(2, utente.cognome);
                preparedStatement.setString(3, utente.codFiscale);
                preparedStatement.setString(4, utente.indirizzo.via);
                preparedStatement.setInt(5, utente.indirizzo.civico);
                preparedStatement.setString(6, utente.indirizzo.cap);
                preparedStatement.setString(7, utente.indirizzo.comune);
                preparedStatement.setString(8, utente.indirizzo.provincia);
                preparedStatement.setString(9, utente.email);
                preparedStatement.setString(10, utente.password);
                preparedStatement.setString(11, utente.username);
                preparedStatement.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
                return e.getMessage();
            } catch (IllegalArgumentException e) {
                return e.getMessage();
            }
            return null;
        } catch (SQLException e) {
            return e.getMessage();
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }

    /**
     * Effettua il login di un utente nel database attraverso l'username e la
     * password.
     * 
     * @param username username dell'utente.
     * @param password password dell'utente.
     * @return oggetto di tipo Utente se l'autenticazione è avvenuta con successo,
     *         altrimenti null.
     */
    public Utente login(String username, String password) {
        String query = "SELECT * FROM utentiregistrati WHERE username = ?";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, username);
            ResultSet resultSet = preparedStatement.executeQuery();

            // Se l'utente esiste, restituiscilo
            if (resultSet.next()) {
                // Verifica la correttezza della password
                if (!BCrypt.checkpw(password, resultSet.getString("password"))) {
                    return null;
                }
                String nome = resultSet.getString("nome");
                String cognome = resultSet.getString("cognome");
                String codFiscale = resultSet.getString("codfisc");
                Indirizzo indirizzo = new Indirizzo(resultSet.getString("via"),
                        resultSet.getInt("civico"), resultSet.getString("cap"),
                        resultSet.getString("comune"), resultSet.getString("provincia"));
                String email = resultSet.getString("email");
                String pw = resultSet.getString("password");
                String user = resultSet.getString("username");
                Utente utente = new Utente(nome, cognome, codFiscale, indirizzo, email, pw, user);
                return utente;
            }

            // Se non esiste un utente con le credenziali specificate, restituisci null
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Ricerca le playlist associate a un dato utente.
     * 
     * @param username username dell'utente.
     * @return lista di Playlist associate all'utente.
     */
    public ArrayList<Playlist> getPlaylist(String username) {
        ArrayList<Playlist> playlists = new ArrayList<>();
        String query = "SELECT * FROM playlist WHERE username = ?";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, username);
            ResultSet resultSet = preparedStatement.executeQuery();

            // Creare oggetti Playlist per le playlist trovate
            while (resultSet.next()) {
                int idPlaylist = resultSet.getInt("id");
                String nome = resultSet.getString("nome");
                playlists.add(new Playlist(idPlaylist, nome, username));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return playlists;
    }

    /**
     * Aggiorna i campi dell'utente identificato dall'username con i nuovi dati.
     * 
     * @param utente utente da modificare con i nuovi dati.
     * @return restituzione di eventuali messaggi di errore.
     */
    public String update(Utente utente) {
        String query = "UPDATE utentiregistrati SET nome = ?, cognome = ?, codfisc = ?, via = ?, civico = ?, cap = ?, comune = ?, provincia = ?, password = ? WHERE username = ?";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            // Eseguire l'operazione di aggiornamento dei dati nel database
            preparedStatement.setString(1, utente.nome);
            preparedStatement.setString(2, utente.cognome);
            preparedStatement.setString(3, utente.codFiscale);
            preparedStatement.setString(4, utente.indirizzo.via);
            preparedStatement.setInt(5, utente.indirizzo.civico);
            preparedStatement.setString(6, utente.indirizzo.cap);
            preparedStatement.setString(7, utente.indirizzo.comune);
            preparedStatement.setString(8, utente.indirizzo.provincia);
            preparedStatement.setString(9, utente.password);
            preparedStatement.setString(10, utente.username);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return e.getMessage();
        }
        return null;
    }

    /**
     * Grazie a questa implementazione è possibile definire quando un utente è
     * uguale a un altro (ovvero se hanno lo stesso username).
     * 
     * @param obj oggetto da confrontare con l'utente corrente.
     * @return true se hanno lo stesso username, false altrimenti.
     */
    @Override
    public boolean equals(Object obj) {
        Utente utente = (Utente) obj;
        return this.username.equals(utente.username);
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