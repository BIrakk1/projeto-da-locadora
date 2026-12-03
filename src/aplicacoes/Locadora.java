package aplicacoes;

import banco.dao.ClienteDAO;
import entidades.Veiculo;
import excecoes.VeiculoJaCadastradoException;
import excecoes.VeiculoIndisponivelException;
import java.util.ArrayList;
import entidades.Cliente;
import java.util.List;
import entidades.Locacao;
import banco.dao.VeiculoDAO;
import java.sql.SQLException;
import banco.dao.LocacaoDAO;

public class Locadora {
    private ArrayList<Veiculo> veiculos = new ArrayList<>();
    private ArrayList<Locacao> locacoes = new ArrayList<>();
    private List<Cliente> clientes = new ArrayList<>();
    private final ClienteDAO clienteDAO = new ClienteDAO(); // serve pro nosso banquinho
    private final LocacaoDAO locacaoDAO = new LocacaoDAO(); // banquinho tb :)


    //parte dos cadastro de veiculos;
    public void cadastroVeiculo(Veiculo a)
            throws VeiculoJaCadastradoException {

        if (buscarPlaca(a.getPlaca()) != null) {
            throw new VeiculoJaCadastradoException(
                    "Veiculo ja cadastrado!"
            );
        }

        try {
            veiculoDAO.salvar(a);
            veiculos.add(a);

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Erro ao salvar veículo no banco de dados.", e
            );
        }
    }

    public Veiculo buscarPlaca(String placa) {
        String placanormal = Veiculo.normalizarPlaca(placa);
        for (Veiculo a : veiculos) {
            if (a.getPlaca().equals(placanormal)) {
                return a;
            }
        }
        return null;
    }

    public void listarVeiculos() {
        for (Veiculo a : veiculos) {
            IO.println("Modelo: " + a.getModelo() +
                    "\nPlaca: " + a.getPlaca() +
                    "\nValor da diária: " + a.getValorDiaria());
            if (a.getDisponibilidade()) {
                IO.println("Veiculo disponivel");
            } else {
                IO.println("Veiculo indisponivel");
            }
        }
    }

    //parte do cadastro de cliente;
    //private int proximoId = 1; Obs.: Descobrir se tem uso ou não. Por enquanto, removida :)

    public static String cpfNormal(String cpf) {
        if (cpf == null || cpf.isBlank()) {
            return "";
        }
        String cpfnormal = cpf.replace(".", "").replace("-", "");
        return cpfnormal;
    }

    public static boolean cpfValido(String cpf) {
        return cpfNormal(cpf).matches("\\d{11}");
    }

    public boolean idExiste(int id) {
        return buscarId(id) != null;
    }

    public boolean cpfExiste(String cpf) {
        return buscarCpf(cpf) != null;
    }

    public Cliente adicionar(int id, String cpf, String nome) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID tem que ser maior que zero."
            );
        } else if (idExiste(id)) {
            throw new IllegalArgumentException(
                    "Já existe cliente com esse ID."
            );
        } else if (!cpfValido(cpf)) {
            throw new IllegalArgumentException("CPF inválido!");
        } else if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome deve ser preenchido."
            );
        }

        String cpfLimpo = cpfNormal(cpf);

        if (cpfExiste(cpfLimpo)) {
            throw new IllegalArgumentException(
                    "Já existe um cliente com este CPF."
            );
        }

        Cliente c = new Cliente(id, cpfLimpo, nome);

        try {
            clienteDAO.salvar(c);
            clientes.add(c);
            return c;

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Erro ao salvar cliente no banco de dados.", e
            );
        }
    }

    public List<Cliente> listar() {
        return clientes;
    }

    public Cliente buscarId(int id) {
        for (Cliente c : clientes) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public Cliente buscarCpf(String cpf) {
        String cpfLimpo = cpfNormal(cpf);

        for (Cliente c : clientes) {
            if (c.getCpf().equals(cpfLimpo)) {
                return c;
            }
        }
        return null;
    }

    public boolean remover(int id) {
        Cliente c = buscarId(id);

        if (c == null) {
            return false;
        }

        try {
            boolean removido = clienteDAO.remover(id);

            if (removido) {
                clientes.remove(c);
            }

            return removido;

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Erro ao remover cliente do banco de dados.", e
            );
        }
    }
    //parte de locação?
    
    public void adicionarLocacao(Locacao locacao) {
        if (locacao == null) {
            System.out.println("Erro: locação inválida.");
            return;
        }
    
        if (locacoes.contains(locacao)) {
            System.out.println("Erro: locação já cadastrada.");
            return;
        }
    
        locacoes.add(locacao);
    }


    public void consultarLocacoes() {
        if (locacoes.isEmpty()) {
            System.out.println("Nenhuma locação cadastrada.");
            return;
        }

        System.out.println("\n========== CONSULTA DE LOCAÇÕES ==========");

        for (Locacao locacao : locacoes) {
            System.out.println("\nCliente: " + locacao.getCliente().getNome());
            System.out.println("Veículo: " + locacao.getVeiculo().getModelo());
            System.out.println("Placa: " + locacao.getVeiculo().getPlaca());
            System.out.println("Dias contratados: " + locacao.getDiasContratados());
            System.out.printf("Valor total: R$ %.2f%n", locacao.getValorTotal());
            System.out.println("Situação: " + (locacao.isAtiva() ? "Ativa" : "Encerrada"));
            System.out.println("------------------------------------------");
        }
    }

    public int quantidadeLocacoes() {

        return locacoes.size();
    }

    //parte de consulta de veículos e registro de locações.
    public Veiculo consultarPorPlaca(String placa) {
        if (placa == null) {
            return null;
        }
        String placaProcurada = Veiculo.normalizarPlaca(placa);
        for (Veiculo a : veiculos) {
            if (a.getPlaca().equalsIgnoreCase(placaProcurada)) {
                return a;
            }
        }
        return null;
    }


    public void exibirVeiculoPorPlaca(String placa) {
        Veiculo a = consultarPorPlaca(placa);
        if (a == null) {
            IO.println("Nenhum veiculo encontrado com a placa informada.");
        } else {
            exibirVeiculo(a);
        }
    }

    public void listarPorDisponibilidade(boolean disponivel) {
        boolean achou = false;
        for (Veiculo a : veiculos) {
            if (a.getDisponibilidade() == disponivel) {
                exibirVeiculo(a);
                achou = true;
            }
        }
        if (!achou) {
            IO.println(disponivel ? "Nenhum veiculo disponivel no momento."
                    : "Nenhum veiculo indisponivel no momento.");
        }
    }

    private void exibirVeiculo(Veiculo a) {
        IO.println("Modelo: " + a.getModelo() +
                "\nPlaca: " + a.getPlaca() +
                "\nValor da diaria: " + a.getValorDiaria() +
                "\n" + (a.getDisponibilidade() ? "Veiculo disponivel" : "Veiculo indisponivel") + "\n");
    }

    public Locacao registrarLocacao(Cliente cliente, Veiculo veiculo, int dias) throws VeiculoIndisponivelException {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente invalido: informe um cliente cadastrado.");
        }
        if (veiculo == null) {
            throw new IllegalArgumentException("Veiculo invalido: informe um veiculo cadastrado.");
        }
        
        if (!clientes.contains(cliente)) {
            throw new IllegalArgumentException("Cliente nao cadastrado: cadastre o cliente antes de locar.");
        }
        if (!veiculos.contains(veiculo)) {
            throw new IllegalArgumentException("Veiculo nao cadastrado: cadastre o veiculo antes de locar.");
        }
        if (dias <= 0) {
            throw new IllegalArgumentException("Dias invalidos: a locacao precisa ter pelo menos 1 dia.");
        }
        if (!veiculo.getDisponibilidade()) {
            throw new VeiculoIndisponivelException("O veiculo de placa " + veiculo.getPlaca() + " ja esta locado.");
        }

        double valorTotal = veiculo.calcularValorLocacao(dias);

        Locacao locacao = new Locacao(
                cliente, veiculo, dias, valorTotal
        );

        try {
            locacaoDAO.salvar(locacao);

            veiculo.setDisponibilidade(false);
            adicionarLocacao(locacao);

            return locacao;

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Erro ao registrar locação no banco de dados.", e
            );
        }
    }
    
    public void devolverLocacao(Locacao locacao) {

        if (locacao == null) {
            throw new IllegalArgumentException(
                    "Locação não encontrada."
            );
        }

        if (!locacoes.contains(locacao)) {
            throw new IllegalArgumentException(
                    "Esta locação não pertence a esta locadora."
            );
        }

        if (!locacao.isAtiva()) {
            throw new IllegalStateException(
                    "Esta locação já foi encerrada."
            );
        }

        try {
            boolean devolvida = locacaoDAO.devolverPorPlaca(
                    locacao.getVeiculo().getPlaca()
            );

            if (!devolvida) {
                throw new IllegalStateException(
                        "Não foi possível registrar a devolução no banco."
                );
            }

            locacao.encerrar();
            locacao.getVeiculo().setDisponibilidade(true);

            IO.println("Devolução realizada com sucesso!");

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Erro ao registrar devolução no banco de dados.", e
            );
        }
    }
    public Locacao buscarLocacaoAtivaPorPlaca(String placa) {
        Veiculo veiculo = consultarPorPlaca(placa);

        if (veiculo == null) {
            return null;
        }

        for (Locacao locacao : locacoes) {
            if (locacao.getVeiculo().equals(veiculo) && locacao.isAtiva()) {
                return locacao;
            }
        }
        return null;
    }
    private final VeiculoDAO veiculoDAO = new VeiculoDAO();

    public Locadora() {
        try {
            veiculos.addAll(veiculoDAO.listarTodos());
            clientes.addAll(clienteDAO.listarTodos());

            locacoes.addAll(
                    locacaoDAO.listarTodos(clientes, veiculos)
            );

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Erro ao carregar dados do banco.", e
            );
        }
    }
}
