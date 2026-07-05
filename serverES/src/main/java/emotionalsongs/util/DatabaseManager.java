package emotionalsongs.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Classe per la gestione del database tramite HikariCP. Si occupa di
 * inizializzare la pool di connessioni e di fornire i metodi per l'ottenimento
 * e la chiusura di una connessione. Per una questione di sicurezza, le
 * credenziali per l'accesso al database vengono caricate da un file .env.
 * 
 * @author Bindella Mattia (748239, VA)
 * @author Riccardo Grazioli (748701, VA)
 * @author Davide Lo Mundo (748745, VA)
 * 
 * @version 2.0
 * @since 2023-09-02
 */
public class DatabaseManager {
    private static HikariDataSource dataSource;

    /**
     * Metodo per l'inizializzazione della pool di connessioni.
     * 
     * @throws SQLException se si verifica un errore durante l'inizializzazione.
     */
    public static void initialize() throws SQLException {
        HikariConfig config = new HikariConfig();

        // Caricamento delle variabili d'ambiente dal file .env
        Dotenv dotenv = Dotenv.configure().filename("config.env").load();
        config.setJdbcUrl(dotenv.get("DB_URL"));
        config.setUsername(dotenv.get("DB_USERNAME"));
        config.setPassword(dotenv.get("DB_PASSWORD"));

        dataSource = new HikariDataSource(config);
    }

    /**
     * Metodo per l'ottenimento di una connessione.
     * 
     * @return connessione al database.
     * @throws SQLException se si verifica un errore durante l'ottenimento della
     *                      connessione.
     */
    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    /**
     * Metodo per la chiusura della connessione.
     * 
     * @param connection connessione da chiudere.
     * @throws SQLException se si verifica un errore durante la chiusura della
     *                      connessione.
     */
    public static void closeConnection(Connection connection) throws SQLException {
        connection.close();
    }

    /**
     * Metodo per la chiusura della pool di connessioni.
     * 
     * @throws SQLException se si verifica un errore durante la chiusura della pool.
     */
    public static void shutdown() throws SQLException {
        dataSource.close();
    }
}
