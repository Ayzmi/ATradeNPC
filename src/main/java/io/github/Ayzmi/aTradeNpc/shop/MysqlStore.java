package io.github.Ayzmi.aTradeNpc.shop;

import org.bukkit.configuration.file.FileConfiguration;
import java.sql.*;

/** A single-server snapshot preserves the complete YAML item and shop representation. */
final class MysqlStore {
    private final String url, username, password;

    MysqlStore(FileConfiguration config) throws ClassNotFoundException {
        url = config.getString("storage.mysql.url");
        username = config.getString("storage.mysql.username");
        password = config.getString("storage.mysql.password");
        Class.forName("com.mysql.cj.jdbc.Driver");
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    String read() throws SQLException {
        try (Connection connection = connect(); Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS atradenpc_snapshot (id INT PRIMARY KEY, payload LONGTEXT NOT NULL) ENGINE=InnoDB");
            try (ResultSet rows = statement.executeQuery("SELECT payload FROM atradenpc_snapshot WHERE id=1")) {
                return rows.next() ? rows.getString(1) : null;
            }
        }
    }

    void initialize(String data) throws SQLException {
        // INSERT IGNORE: if another server created the snapshot at the same time, keep that data.
        try (Connection connection = connect(); PreparedStatement statement = connection.prepareStatement(
                "INSERT IGNORE INTO atradenpc_snapshot (id,payload) VALUES (1,?)")) {
            statement.setString(1, data);
            statement.executeUpdate();
        }
    }

    void write(String data) throws SQLException {
        try (Connection connection = connect(); PreparedStatement statement = connection.prepareStatement(
                "UPDATE atradenpc_snapshot SET payload=? WHERE id=1")) {
            statement.setString(1, data);
            if (statement.executeUpdate() != 1) throw new SQLException("Shop snapshot is missing; refusing to recreate it");
        }
    }
}
