package br.com.imobiliaria.conexaoPostgress;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectaPostgress {

    // Constantes para não precisar ficar passando por parâmetro toda hora
    private static final String URL = "jdbc:postgresql://localhost:5432/Imobiliaria-Winchester";
    private static final String USER = "postgres";
    private static final String PASS = "sua_senha";

    private Connection con = null;


    public Connection getCon() {
        return this.con;
    }

    public static Connection getConexao() throws SQLException {
        try {
            // No Java moderno e Maven, o Class.forName costuma ser opcional,
            // mas mantê-lo não faz mal.
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver do PostgreSQL não encontrado", e);
        }
    }
}
