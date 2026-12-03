
package banco.dao;

import banco.Conexao;
import entidades.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

    public class ClienteDAO {

        public void salvar(Cliente cliente) throws SQLException {

            String sql = """
                INSERT INTO clientes (id, cpf, nome)
                VALUES (?, ?, ?)
                """;

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setInt(1, cliente.getId());
                stmt.setString(2, cliente.getCpf());
                stmt.setString(3, cliente.getNome());

                stmt.executeUpdate();
            }
        }

        public Cliente buscarPorId(int id) throws SQLException {

            String sql = "SELECT * FROM clientes WHERE id = ?";

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setInt(1, id);

                try (ResultSet resultado = stmt.executeQuery()) {

                    if (resultado.next()) {
                        return converterCliente(resultado);
                    }
                }
            }

            return null;
        }

        public Cliente buscarPorCpf(String cpf) throws SQLException {

            String sql = "SELECT * FROM clientes WHERE cpf = ?";

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setString(1, cpf);

                try (ResultSet resultado = stmt.executeQuery()) {

                    if (resultado.next()) {
                        return converterCliente(resultado);
                    }
                }
            }

            return null;
        }

        public List<Cliente> listarTodos() throws SQLException {

            List<Cliente> clientes = new ArrayList<>();

            String sql = "SELECT * FROM clientes ORDER BY id";

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement stmt = conexao.prepareStatement(sql);
                 ResultSet resultado = stmt.executeQuery()) {

                while (resultado.next()) {
                    clientes.add(converterCliente(resultado));
                }
            }

            return clientes;
        }

        public boolean remover(int id) throws SQLException {

            String sql = "DELETE FROM clientes WHERE id = ?";

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setInt(1, id);

                return stmt.executeUpdate() > 0;
            }
        }

        private Cliente converterCliente(ResultSet resultado)
                throws SQLException {

            int id = resultado.getInt("id");
            String cpf = resultado.getString("cpf");
            String nome = resultado.getString("nome");

            return new Cliente(id, cpf, nome);
        }
    }
