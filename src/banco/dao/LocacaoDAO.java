
package banco.dao;

import banco.Conexao;
import entidades.Cliente;
import entidades.Locacao;
import entidades.Veiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LocacaoDAO {

    public void salvar(Locacao locacao) throws SQLException {

        String sqlLocacao = """
                INSERT INTO locacoes
                (cliente_id, veiculo_placa, dias, valor_total, ativa)
                VALUES (?, ?, ?, ?, ?)
                """;

        String sqlVeiculo =
                "UPDATE veiculos SET disponivel = 0 WHERE placa = ?";

        try (Connection conexao = Conexao.conectar()) {

            conexao.setAutoCommit(false);

            try (PreparedStatement stmtLocacao =
                         conexao.prepareStatement(sqlLocacao);
                 PreparedStatement stmtVeiculo =
                         conexao.prepareStatement(sqlVeiculo)) {

                stmtLocacao.setInt(1, locacao.getCliente().getId());
                stmtLocacao.setString(2, locacao.getVeiculo().getPlaca());
                stmtLocacao.setInt(3, locacao.getDiasContratados());
                stmtLocacao.setDouble(4, locacao.getValorTotal());
                stmtLocacao.setInt(5, locacao.isAtiva() ? 1 : 0);

                stmtLocacao.executeUpdate();

                stmtVeiculo.setString(1, locacao.getVeiculo().getPlaca());
                stmtVeiculo.executeUpdate();

                conexao.commit();

            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    public List<Locacao> listarTodos(
            List<Cliente> clientes,
            List<Veiculo> veiculos) throws SQLException {

        List<Locacao> locacoes = new ArrayList<>();

        String sql = "SELECT * FROM locacoes ORDER BY id";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                int clienteId = resultado.getInt("cliente_id");
                String placa = resultado.getString("veiculo_placa");

                Cliente cliente = null;
                Veiculo veiculo = null;

                for (Cliente c : clientes) {
                    if (c.getId() == clienteId) {
                        cliente = c;
                        break;
                    }
                }

                for (Veiculo v : veiculos) {
                    if (v.getPlaca().equals(placa)) {
                        veiculo = v;
                        break;
                    }
                }

                if (cliente == null || veiculo == null) {
                    throw new SQLException(
                            "Cliente ou veículo não encontrado para uma locação."
                    );
                }

                int dias = resultado.getInt("dias");
                double valor = resultado.getDouble("valor_total");
                boolean ativa = resultado.getInt("ativa") == 1;

                Locacao locacao = new Locacao(
                        cliente, veiculo, dias, valor
                );

                if (!ativa) {
                    locacao.encerrar();
                } else {
                    veiculo.setDisponibilidade(false);
                }

                locacoes.add(locacao);
            }
        }

        return locacoes;
    }

    public boolean devolverPorPlaca(String placa) throws SQLException {

        String sqlLocacao = """
                UPDATE locacoes
                SET ativa = 0
                WHERE veiculo_placa = ? AND ativa = 1
                """;

        String sqlVeiculo =
                "UPDATE veiculos SET disponivel = 1 WHERE placa = ?";

        try (Connection conexao = Conexao.conectar()) {

            conexao.setAutoCommit(false);

            try (PreparedStatement stmtLocacao =
                         conexao.prepareStatement(sqlLocacao);
                 PreparedStatement stmtVeiculo =
                         conexao.prepareStatement(sqlVeiculo)) {

                stmtLocacao.setString(1, placa);

                int atualizadas = stmtLocacao.executeUpdate();

                if (atualizadas == 0) {
                    conexao.rollback();
                    return false;
                }

                stmtVeiculo.setString(1, placa);
                stmtVeiculo.executeUpdate();

                conexao.commit();
                return true;

            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        }
    }
}
