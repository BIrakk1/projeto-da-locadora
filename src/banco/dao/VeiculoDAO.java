package banco.dao;
import banco.Conexao;
import entidades.Veiculo;
import entidades.Carro;
import entidades.Motocicleta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

    public class VeiculoDAO {

        public void salvar(Veiculo veiculo) throws SQLException {

            String sql = """
                INSERT INTO veiculos
                (placa, modelo, diaria, tipo, disponivel)
                VALUES (?, ?, ?, ?, ?)
                """;

            String tipo;

            if (veiculo instanceof Carro) {
                tipo = "CARRO";
            } else if (veiculo instanceof Motocicleta) {
                tipo = "MOTOCICLETA";
            } else {
                throw new IllegalArgumentException("Tipo de veículo desconhecido!");
            }

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setString(1, veiculo.getPlaca());
                stmt.setString(2, veiculo.getModelo());
                stmt.setDouble(3, veiculo.getValorDiaria());
                stmt.setString(4, tipo);
                stmt.setInt(5, veiculo.getDisponibilidade() ? 1 : 0);

                stmt.executeUpdate();
            }
        }

        public Veiculo buscarPorPlaca(String placa) throws SQLException {

            String sql = "SELECT * FROM veiculos WHERE placa = ?";

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setString(1, Veiculo.normalizarPlaca(placa));

                try (ResultSet resultado = stmt.executeQuery()) {

                    if (resultado.next()) {
                        return converterVeiculo(resultado);
                    }
                }
            }

            return null;
        }

        public List<Veiculo> listarTodos() throws SQLException {

            List<Veiculo> veiculos = new ArrayList<>();

            String sql = "SELECT * FROM veiculos ORDER BY modelo";

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement stmt = conexao.prepareStatement(sql);
                 ResultSet resultado = stmt.executeQuery()) {

                while (resultado.next()) {
                    veiculos.add(converterVeiculo(resultado));
                }
            }

            return veiculos;
        }

        public boolean atualizarDisponibilidade(String placa, boolean disponivel)
                throws SQLException {

            String sql = "UPDATE veiculos SET disponivel = ? WHERE placa = ?";

            try (Connection conexao = Conexao.conectar();
                 PreparedStatement stmt = conexao.prepareStatement(sql)) {

                stmt.setInt(1, disponivel ? 1 : 0);
                stmt.setString(2, Veiculo.normalizarPlaca(placa));

                return stmt.executeUpdate() > 0;
            }
        }

        private Veiculo converterVeiculo(ResultSet resultado) throws SQLException {

            String modelo = resultado.getString("modelo");
            String placa = resultado.getString("placa");
            double diaria = resultado.getDouble("diaria");
            String tipo = resultado.getString("tipo");
            boolean disponivel = resultado.getInt("disponivel") == 1;

            Veiculo veiculo;

            if (tipo.equals("CARRO")) {
                veiculo = new Carro(modelo, placa, diaria);
            } else if (tipo.equals("MOTOCICLETA")) {
                veiculo = new Motocicleta(modelo, placa, diaria);
            } else {
                throw new SQLException("Tipo de veículo inválido no banco: " + tipo);
            }

            veiculo.setDisponibilidade(disponivel);

            return veiculo;
        }
    }
