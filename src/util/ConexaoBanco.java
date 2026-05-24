package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {

    private static final String URL      = "jdbc:postgresql://localhost:5432/whatsapp_db";
    private static final String USUARIO  = "postgres";
    private static final String SENHA    = "postgres";

    public static Connection getConexao() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver PostgreSQL não encontrado: " + e.getMessage());
        }
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
