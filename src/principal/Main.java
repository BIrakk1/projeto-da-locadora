package principal;

import banco.Conexao;
import entidades.*;
import excecoes.VeiculoIndisponivelException;
import excecoes.VeiculoJaCadastradoException;
import aplicacoes.Locadora;

public class Main {
    public static void main(String[] args) {
        Conexao.criarTabelas();
        int opcao = -1;
        Locadora locadora = new Locadora();
        while (opcao != 0) {
            IO.println("\n===== LOCADORA DE VEÍCULOS =====");
            IO.println("1 - Cadastrar veículo");
            IO.println("2 - Cadastrar cliente");
            IO.println("3 - Listar veículos");
            IO.println("4 - Buscar veículo por placa");
            IO.println("5 - Registrar locação");
            IO.println("6 - Devolver veículo");
            IO.println("7 - Consultar locações");
            IO.println("8 - Listar clientes");
            IO.println("0 - Sair");
            IO.print("Escolha uma opção: ");

            opcao = lerInteiro("Digite a opção desejada: ");

            switch (opcao) {
                case 0:
                    IO.println("Encerrando aplicação...");
                    break;
                case 1:
                    IO.println("\n===== CADASTRO DE VEÍCULO =====");
                    IO.println("1 - Carro");
                    IO.println("2 - Motocicleta");

                    int tipo = lerInteiro("Escolha o tipo de veiculo: ");

                    if (tipo != 1 && tipo != 2) {
                        IO.println("Tipo inválido!");
                        break;
                    }

                    String modelo = IO.readln("Modelo: ");
                    String placa = IO.readln("Placa no padrão mercosul (ABC1D23): ");
                    double diaria = lerDouble("Valor da diaria: ");

                    try {
                        Veiculo veiculo;

                        if (tipo == 1) {
                            veiculo = new Carro(modelo, placa, diaria);
                        } else {
                            veiculo = new Motocicleta(modelo, placa, diaria);
                        }

                        locadora.cadastroVeiculo(veiculo);

                        IO.println("Veículo cadastrado com sucesso!");

                    } catch (VeiculoJaCadastradoException | IllegalArgumentException e) {
                        IO.println("Erro ao cadastrar: " + e.getMessage());
                    }
                    break;

                case 2:
                    IO.println("\n===== CADASTRO DE CLIENTE =====");
                    int id = lerInteiro("ID: ");
                    String cpf = IO.readln("CPF: ");
                    String nome = IO.readln("Nome: ");

                    try {
                        locadora.adicionar(id, cpf, nome);
                        IO.println("Cliente cadastrado com sucesso!");

                    } catch (IllegalArgumentException e) {
                        IO.println("Erro ao cadastrar cliente: " + e.getMessage());
                    }

                    break;

                case 3:
                    IO.println("\n===== VEÍCULOS CADASTRADOS =====");
                    locadora.listarVeiculos();
                    break;

                case 4:
                    IO.println("\n===== BUSCAR VEÍCULO =====");
                    String placaBusca = IO.readln("Informe a placa do veiculo: ");
                    locadora.exibirVeiculoPorPlaca(placaBusca);
                    break;

                case 5:
                    IO.println("===== REGISTRO DE LOCAÇÃO =====");
                    int idCliente = lerInteiro("ID do cliente: ");
                    Cliente cliente = locadora.buscarId(idCliente);
                    if (cliente == null) {
                        IO.println("Registro de cliente não encontrado!");
                        break;
                    }

                    String placaVeiculo = IO.readln("Informe a placa do veiculo: ");
                    Veiculo veiculo = locadora.buscarPlaca(placaVeiculo);
                    if (veiculo == null) {
                        IO.println("Veiculo não encontrado!");
                        break;
                    }
                    int dias = lerInteiro("Digite a quantidade de dias: ");

                    if (dias <= 0) {
                        IO.println("A quantidade de dias deve ser maior que zero!");
                        break;
                    }
                    try {
                        Locacao locacao = locadora.registrarLocacao(cliente, veiculo, dias);
                        IO.println("Locação registrada com sucesso!");
                        IO.println("Valor total: R$ " + locacao.getValorTotal());

                    } catch (VeiculoIndisponivelException | IllegalArgumentException e) {
                        IO.println("Erro ao registrar locação: " + e.getMessage());
                    }
                    break;

                case 6:
                    IO.println("\n===== DEVOLUÇÃO DE VEÍCULO =====");

                    String placaDevolucao = IO.readln("Placa do veículo: ");

                    Locacao locacaoAtiva = locadora.buscarLocacaoAtivaPorPlaca(placaDevolucao);

                    if (locacaoAtiva == null) {
                        IO.println("Nenhuma locação ativa encontrada para essa placa.");
                        break;
                    }

                    try {
                        locadora.devolverLocacao(locacaoAtiva);
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        IO.println("Erro na devolução: " + e.getMessage());
                    }

                    break;

                case 7:
                    IO.println("\n===== CONSULTA DE LOCAÇÕES =====");
                    locadora.consultarLocacoes();
                    break;

                case 8:
                    if (locadora.listar().isEmpty()) {
                        IO.println("Nenhum cliente cadastrado.");
                    } else {
                        for (Cliente c : locadora.listar()) {
                            IO.println(c);
                        }
                    }
                    break;
                default:
                    IO.println("Opção inválida!");
                    break;
            }
        }
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(IO.readln(mensagem));
            } catch (NumberFormatException e) {
                IO.println("Digite um número inteiro válido!");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                double valor = Double.parseDouble(
                        IO.readln(mensagem).replace(",", ".")
                );

                if (!Double.isFinite(valor)) {
                    throw new NumberFormatException();
                }

                return valor;

            } catch (NumberFormatException e) {
                IO.println("Digite um valor numérico válido!");
            }
        }
    }
}