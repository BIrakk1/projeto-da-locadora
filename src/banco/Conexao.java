package banco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {
    private static final String URL = "jdbc:sqlite:locadora.db";

    public static Connection conectar() throws SQLException {
        Connection conexao = DriverManager.getConnection(URL);

        try (Statement stmt = conexao.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON");
        }

        return conexao;
    }

        public static void criarTabelas () {

            String sqlVeiculos = """
            CREATE TABLE IF NOT EXISTS veiculos (
                placa TEXT PRIMARY KEY,
                modelo TEXT NOT NULL,
                diaria REAL NOT NULL,
                tipo TEXT NOT NULL,
                disponivel INTEGER NOT NULL
            )
        """;

            String sqlClientes = """
            CREATE TABLE IF NOT EXISTS clientes (
                id INTEGER PRIMARY KEY,
                cpf TEXT NOT NULL UNIQUE,
                nome TEXT NOT NULL
            )
        """;

            String sqlLocacoes = """
            CREATE TABLE IF NOT EXISTS locacoes (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                cliente_id INTEGER NOT NULL,
                veiculo_placa TEXT NOT NULL,
                dias INTEGER NOT NULL,
                valor_total REAL NOT NULL,
                ativa INTEGER NOT NULL,
                FOREIGN KEY (cliente_id) REFERENCES clientes(id),
                FOREIGN KEY (veiculo_placa) REFERENCES veiculos(placa)
            )
        """;

            try (Connection conexao = conectar();
                 Statement stmt = conexao.createStatement()) {

                stmt.execute(sqlVeiculos);
                stmt.execute(sqlClientes);
                stmt.execute(sqlLocacoes);

                System.out.println("Banco de dados conectado e tabelas verificadas!");

            } catch (SQLException e) {
                System.out.println("Erro ao criar tabelas: " + e.getMessage());
            }
        }
    }
