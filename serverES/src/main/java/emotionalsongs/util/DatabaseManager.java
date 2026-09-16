package emotionalsongs.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Manages the database connection pool through HikariCP. Database credentials
 * are loaded from environment variables or from config.env when available.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
 */
public final class DatabaseManager {
    private static HikariDataSource dataSource;

    private DatabaseManager() {
    }

    /**
     * Metodo per l'inizializzazione della pool di connessioni.
     * 
     * @throws SQLException se si verifica un errore durante l'inizializzazione.
     */
    public static synchronized void initialize() throws SQLException {
        if (dataSource != null) {
            return;
        }

        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().filename("config.env").load();
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(resolveSetting("DB_URL", dotenv));
        config.setUsername(resolveSetting("DB_USERNAME", dotenv));
        config.setPassword(resolveSetting("DB_PASSWORD", dotenv));

        dataSource = new HikariDataSource(config);
    }

    /**
     * Metodo per l'ottenimento di una connessione.
     * 
     * @return connessione al database.
     * @throws SQLException se si verifica un errore durante l'ottenimento della
     *                      connessione.
     */
    public static synchronized Connection getConnection() throws SQLException {
        if (dataSource == null) {
            initialize();
        }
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
        if (connection != null) {
            connection.close();
        }
    }

    /**
     * Metodo per la chiusura della pool di connessioni.
     * 
     * @throws SQLException se si verifica un errore durante la chiusura della pool.
     */
    public static synchronized void shutdown() throws SQLException {
        if (dataSource != null) {
            dataSource.close();
            dataSource = null;
        }
    }

    private static String resolveSetting(String key, Dotenv dotenv) throws SQLException {
        String value = System.getenv(key);

        if (value == null || value.isBlank()) {
            value = dotenv.get(key);
        }

        if (value == null || value.isBlank()) {
            throw new SQLException("Missing required database setting: " + key);
        }

        return value;
    }
}
