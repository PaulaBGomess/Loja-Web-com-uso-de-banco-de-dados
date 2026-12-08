package br.edu.ifto.web.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionFactory {
    private ConnectionFactory() {
    }

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(
                System.getenv().getOrDefault("LOJA_JDBC_URL", "jdbc:postgresql://localhost:5432/loja"),
                System.getenv().getOrDefault("LOJA_DB_USUARIO", "loja"),
                System.getenv().getOrDefault("LOJA_DB_SENHA", "loja_demo"));
    }
}
