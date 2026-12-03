
package principal;

import banco.Conexao;
import banco.dao.ClienteDAO;
import banco.dao.VeiculoDAO;
import banco.dao.LocacaoDAO;
import entidades.Cliente;
import entidades.Carro;
import entidades.Veiculo;
import entidades.Locacao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class TesteBancoDados {

    private static int aprovados = 0;
    private static int reprovados = 0;

    private static int idCliente;
    private static String cpf;
    private static String placa;

    private static Cliente cliente;
    private static Veiculo veiculo;

    private static ClienteDAO clienteDAO = new ClienteDAO();
    private static VeiculoDAO veiculoDAO = new VeiculoDAO();
    private static LocacaoDAO locacaoDAO = new LocacaoDAO();

    private interface Verificacao {
        boolean executar() throws Exception;
    }

    private static void testar(String nome, Verificacao verificacao) {
        try {
            if (verificacao.executar()) {
                System.out.println("[APROVADO] " + nome);
                aprovados++;
            } else {
                System.out.println("[REPROVADO] " + nome);
                reprovados++;
            }
        } catch (Exception e) {
            System.out.println("[REPROVADO] " + nome
                    + " - " + e.getMessage());
            reprovados++;
        }
    }

    public static void main(String[] args) {

        prepararDados();

        cliente = new Cliente(
                idCliente, cpf, "Cliente Teste Banco"
        );

        veiculo = new Carro(
                "Carro Teste Banco", placa, 100.00
        );

        System.out.println("========================================");
        System.out.println("       TESTES DO BANCO DE DADOS");
        System.out.println("========================================");

        try {

            Conexao.criarTabelas();

            testar("Conexão com o banco SQLite", () -> {
                try (Connection conexao = Conexao.conectar()) {
                    return conexao != null && !conexao.isClosed();
                }
            });

            testar("Verificação das três tabelas", () -> {
                String sql = """
                    SELECT COUNT(*) AS quantidade
                    FROM sqlite_master
                    WHERE type = 'table'
                    AND name IN ('clientes', 'veiculos', 'locacoes')
                    """;

                try (Connection conexao = Conexao.conectar();
                     PreparedStatement stmt =
                             conexao.prepareStatement(sql);
                     ResultSet resultado = stmt.executeQuery()) {

                    return resultado.next()
                            && resultado.getInt("quantidade") == 3;
                }
            });

            testar("Cadastro de cliente", () -> {
                clienteDAO.salvar(cliente);

                Cliente encontrado =
                        clienteDAO.buscarPorId(idCliente);

                return encontrado != null
                        && encontrado.getNome().equals(
                        "Cliente Teste Banco"
                );
            });

            testar("Busca de cliente por CPF", () -> {
                Cliente encontrado =
                        clienteDAO.buscarPorCpf(cpf);

                return encontrado != null
                        && encontrado.getId() == idCliente;
            });

            testar("Listagem de clientes", () -> {
                List<Cliente> clientes =
                        clienteDAO.listarTodos();

                return clientes.stream().anyMatch(c ->
                        c.getId() == idCliente
                );
            });

            testar("Bloqueio de CPF duplicado", () -> {
                try {
                    clienteDAO.salvar(
                            new Cliente(
                                    idCliente + 1,
                                    cpf,
                                    "Cliente Duplicado"
                            )
                    );

                    return false;

                } catch (SQLException e) {
                    return true;
                }
            });

            testar("Cadastro de veículo", () -> {
                veiculoDAO.salvar(veiculo);

                Veiculo encontrado =
                        veiculoDAO.buscarPorPlaca(placa);

                return encontrado != null
                        && encontrado instanceof Carro;
            });

            testar("Bloqueio de placa duplicada", () -> {
                try {
                    veiculoDAO.salvar(
                            new Carro(
                                    "Carro Duplicado",
                                    placa,
                                    120.00
                            )
                    );

                    return false;

                } catch (SQLException e) {
                    return true;
                }
            });

            testar("Listagem de veículos", () -> {
                List<Veiculo> veiculos =
                        veiculoDAO.listarTodos();

                return veiculos.stream().anyMatch(v ->
                        v.getPlaca().equals(placa)
                );
            });

            testar("Atualização da disponibilidade", () -> {
                boolean atualizado =
                        veiculoDAO.atualizarDisponibilidade(
                                placa, false
                        );

                Veiculo encontrado =
                        veiculoDAO.buscarPorPlaca(placa);

                return atualizado
                        && encontrado != null
                        && !encontrado.getDisponibilidade();
            });

            testar("Cadastro e consulta de locação", () -> {

                veiculoDAO.atualizarDisponibilidade(
                        placa, true
                );

                Locacao locacao = new Locacao(
                        cliente,
                        veiculo,
                        2,
                        veiculo.calcularValorLocacao(2)
                );

                locacaoDAO.salvar(locacao);

                List<Cliente> clientes =
                        clienteDAO.listarTodos();

                List<Veiculo> veiculos =
                        veiculoDAO.listarTodos();

                List<Locacao> locacoes =
                        locacaoDAO.listarTodos(
                                clientes, veiculos
                        );

                return locacoes.stream().anyMatch(l ->
                        l.getCliente().getId() == idCliente
                                && l.getVeiculo().getPlaca().equals(placa)
                                && l.isAtiva()
                );
            });

            testar("Locação deixa veículo indisponível", () -> {
                Veiculo encontrado =
                        veiculoDAO.buscarPorPlaca(placa);

                return encontrado != null
                        && !encontrado.getDisponibilidade();
            });

            testar("Devolução libera o veículo", () -> {
                boolean devolvida =
                        locacaoDAO.devolverPorPlaca(placa);

                Veiculo encontrado =
                        veiculoDAO.buscarPorPlaca(placa);

                return devolvida
                        && encontrado != null
                        && encontrado.getDisponibilidade();
            });

            testar("Bloqueio de segunda devolução", () ->
                    !locacaoDAO.devolverPorPlaca(placa)
            );

        } catch (Exception e) {
            System.out.println("ERRO NA PREPARAÇÃO DOS TESTES: "
                    + e.getMessage());

        } finally {
            limparDados();
        }

        System.out.println();
        System.out.println("========================================");
        System.out.println("           RESULTADO DOS TESTES");
        System.out.println("========================================");

        System.out.println("Aprovados: " + aprovados);
        System.out.println("Reprovados: " + reprovados);
        System.out.println("Total: " + (aprovados + reprovados));

        System.out.println("========================================");
    }

    private static void prepararDados() {
        long agora = System.currentTimeMillis();

        idCliente = 1_000_000_000
                + (int) (agora % 1_000_000_000L);

        cpf = String.format(
                "%011d",
                agora % 100_000_000_000L
        );

        int codigo = (int) ((agora / 1000) % 2600);

        char letra = (char) ('A' + (codigo / 100) % 26);

        placa = String.format(
                "TST%d%c%02d",
                (codigo / 260) % 10,
                letra,
                codigo % 100
        );
    }

    private static void limparDados() {

        try (Connection conexao = Conexao.conectar()) {

            String sqlLocacao =
                    "DELETE FROM locacoes "
                            + "WHERE cliente_id = ? OR veiculo_placa = ?";

            try (PreparedStatement stmt =
                         conexao.prepareStatement(sqlLocacao)) {

                stmt.setInt(1, idCliente);
                stmt.setString(2, placa);
                stmt.executeUpdate();
            }

            String sqlCliente =
                    "DELETE FROM clientes WHERE id = ?";

            try (PreparedStatement stmt =
                         conexao.prepareStatement(sqlCliente)) {

                stmt.setInt(1, idCliente);
                stmt.executeUpdate();
            }

            String sqlVeiculo =
                    "DELETE FROM veiculos WHERE placa = ?";

            try (PreparedStatement stmt =
                         conexao.prepareStatement(sqlVeiculo)) {

                stmt.setString(1, placa);
                stmt.executeUpdate();
            }

            System.out.println(
                    "Dados temporários removidos."
            );

        } catch (SQLException e) {
            System.out.println(
                    "Erro ao limpar dados: " + e.getMessage()
            );
        }
    }
}

