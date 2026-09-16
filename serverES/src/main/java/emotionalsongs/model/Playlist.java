package emotionalsongs.model;

import java.io.Serializable;
import java.rmi.RemoteException;
import java.sql.*;
import java.util.ArrayList;

import emotionalsongs.remote.RemotePlaylist;
import emotionalsongs.util.DatabaseManager;

/**
 * Represents a playlist as a container for songs.
 * 
 * Implements {@code Serializable} so the object can be serialized and sent
 * between client and server.
 * Implements {@link RemotePlaylist} to expose remote operations.
 * 
 * @author Bindella Mattia
 * @author Davide Lo Mundo
 * 
 * @version 3.0
 * @since 2026-09-16
 */
public class Playlist implements Serializable, RemotePlaylist {
    // Attributi
    private static final long serialVersionUID = 1L;
    private int ID;
    private String nome;
    private String username;

    /**
    * Creates an empty {@code Playlist} instance.
    * 
    * @throws RemoteException if a remote communication error occurs.
     */
    public Playlist() throws RemoteException {
        super();
    }

    /**
    * Creates a parameterized playlist instance.
    * 
    * @param ID       the playlist ID.
    * @param nome     the playlist name.
    * @param username the owner username.
     */
    public Playlist(int ID, String nome, String username) {
        this.ID = ID;
        this.nome = nome;
        this.username = username;
    }

    /**
    * Returns the playlist ID.
    * 
    * @return the playlist ID.
     */
    public int getID() {
        return this.ID;
    }

    /**
    * Returns the playlist name.
    * 
    * @return the playlist name.
     */
    public String getNome() {
        return this.nome;
    }

    /**
    * Returns the owner username.
    * 
    * @return the owner username.
     */
    public String getUsername() {
        return this.username;
    }

    /**
    * Registers a playlist while preserving ID uniqueness.
    * 
    * @param nome     the playlist name.
    * @param username the owner username.
     */
    public void RegistraPlaylist(String nome, String username) {
        String query = "INSERT INTO playlist (nome, username) VALUES (?, ?)";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, nome);
            preparedStatement.setString(2, username);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
    * Adds a song to the current playlist.
    * 
    * @param idPlaylist the playlist ID.
    * @param idCanzone the song ID.
     */
    public void addCanzone(int idPlaylist, String idCanzone) {
        String query = "INSERT INTO Appartiene (idPlaylist, idCanzone) VALUES (?, ?) ON CONFLICT DO NOTHING";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement insertStatement = connection.prepareStatement(query)) {

            insertStatement.setInt(1, idPlaylist);
            insertStatement.setString(2, idCanzone);
            insertStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
    * Returns the songs in a playlist.
    * 
    * @param idPlaylist the playlist ID.
    * 
    * @return the songs in the playlist.
     */
    public ArrayList<Canzone> getCanzoni(int idPlaylist) {
        ArrayList<Canzone> canzoni = new ArrayList<Canzone>();
        String query = "SELECT * FROM Canzoni WHERE id IN (SELECT idCanzone FROM Appartiene WHERE idPlaylist = ?);";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, idPlaylist);
            ResultSet resultSet = preparedStatement.executeQuery();

            // Gestione del risultato della query e altre operazioni
            while (resultSet.next()) {
                Canzone canzone = new Canzone(resultSet.getString("id"), resultSet.getString("titolo"),
                        resultSet.getInt("durata"), resultSet.getDate("data"));
                canzoni.add(canzone);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return canzoni;
    }

    /**
    * Returns a {@code String} containing all playlist data.
    * 
    * @return a {@code String} containing all playlist data.
     */
    @Override
    public String toString() {
        return ID + ", " + nome + ", " + username;
    }
}