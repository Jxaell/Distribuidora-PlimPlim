package cl.duoc.distribuidoraplimplim.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDatabase {
    private static final String URL = "jdbc:mysql://localhost:3306/distribuidora_fx";
    private static final String USER = "root";

    private static final String PASSWORD = "";

    private ConexionDatabase() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
