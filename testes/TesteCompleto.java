
package principal;

import aplicacoes.Locadora;
import entidades.Cliente;
import entidades.Carro;
import entidades.Motocicleta;
import entidades.Veiculo;
import entidades.Locacao;
import excecoes.VeiculoJaCadastradoException;
import excecoes.VeiculoIndisponivelException;

public class TesteCompleto {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       TESTES DO PROJETO");
        System.out.println("======================================");

        testarCT01();
        testarCT02();
        testarCT03();
        testarCT04();
        testarCT05();
        testarCT06();
        testarCT07();
        testarCT08();

        testarDiariaInvalida();
        testarPlacaInvalida();
        testarClienteNulo();
        testarVeiculoNulo();
        testarIdInvalido();
        testarIdDuplicado();
        testarCpfInvalido();
        testarCpfDuplicado();

        System.out.println("\n======================================");
        System.out.println("          FIM DOS TESTES");
        System.out.println("======================================");
    }

    public static void resultado(String teste, boolean passou) {
        System.out.println(teste + ": "
                + (passou ? "APROVADO" : "REPROVADO"));
    }

    // CT01 - Cadastro de veículo

    public static void testarCT01() {
        System.out.println("\nCT01 - CADASTRO DE VEICULO");

        Locadora locadora = new Locadora();
        Veiculo carro = new Carro("Gol", "ABC1234", 100);

        try {
            locadora.cadastroVeiculo(carro);

            resultado("Cadastro de veículo novo",
                    locadora.buscarPlaca("ABC1234") == carro);

        } catch (VeiculoJaCadastradoException e) {
            resultado("Cadastro de veículo novo", false);
        }
    }

    // CT02 - Placa duplicada

    public static void testarCT02() {
        System.out.println("\nCT02 - PLACA DUPLICADA");

        Locadora locadora = new Locadora();

        try {
            locadora.cadastroVeiculo(
                    new Carro("Gol", "ABC1234", 100));

            locadora.cadastroVeiculo(
                    new Carro("Onix", "ABC1234", 150));

            resultado("Bloqueio de placa duplicada", false);

        } catch (VeiculoJaCadastradoException e) {
            resultado("Bloqueio de placa duplicada", true);
        }
    }

    // CT03 - Locação de carro

    public static void testarCT03() {
        System.out.println("\nCT03 - LOCACAO DE CARRO");

        Locadora locadora = new Locadora();

        Cliente cliente = new Cliente(
                1, "12345678900", "Carlos");

        Veiculo carro = new Carro(
                "Gol", "ABC1234", 100);

        try {
            Locacao locacao =
                    locadora.registrarLocacao(cliente, carro, 2);

            System.out.printf("Valor calculado: R$ %.2f%n",
                    locacao.getValorTotal());

            resultado("Carro por 2 dias - R$ 240,00",
                    Math.abs(locacao.getValorTotal() - 240) < 0.01);

        } catch (VeiculoIndisponivelException e) {
            resultado("Carro por 2 dias", false);
        }
    }

    // CT04 - Locação de motocicleta

    public static void testarCT04() {
        System.out.println("\nCT04 - LOCACAO DE MOTOCICLETA");

        Locadora locadora = new Locadora();

        Cliente cliente = new Cliente(
                2, "98765432100", "Mariana");

        Veiculo moto = new Motocicleta(
                "CG 160", "XYZ5678", 100);

        try {
            Locacao locacao =
                    locadora.registrarLocacao(cliente, moto, 7);

            System.out.printf("Valor calculado: R$ %.2f%n",
                    locacao.getValorTotal());

            resultado("Motocicleta por 7 dias - R$ 630,00",
                    Math.abs(locacao.getValorTotal() - 630) < 0.01);

        } catch (VeiculoIndisponivelException e) {
            resultado("Motocicleta por 7 dias", false);
        }
    }

    // CT05 - Veículo indisponível

    public static void testarCT05() {
        System.out.println("\nCT05 - VEICULO INDISPONIVEL");

        Locadora locadora = new Locadora();

        Cliente cliente = new Cliente(
                1, "12345678900", "Carlos");

        Veiculo carro = new Carro(
                "Gol", "ABC1234", 100);

        try {
            locadora.registrarLocacao(cliente, carro, 2);

            try {
                locadora.registrarLocacao(cliente, carro, 3);
                resultado("Bloqueio de veículo alugado", false);

            } catch (VeiculoIndisponivelException e) {
                resultado("Bloqueio de veículo alugado",
                        !carro.getDisponibilidade()
                                && locadora.quantidadeLocacoes() == 1);
            }

        } catch (VeiculoIndisponivelException e) {
            resultado("Preparação do teste", false);
        }
    }

    // CT06 - Dias inválidos

    public static void testarCT06() {
        System.out.println("\nCT06 - DIAS INVALIDOS");

        Locadora locadora = new Locadora();

        Cliente cliente = new Cliente(
                1, "12345678900", "Carlos");

        Veiculo carro = new Carro(
                "Gol", "ABC1234", 100);

        try {
            locadora.registrarLocacao(cliente, carro, 0);
            resultado("Bloqueio de locação com zero dias", false);

        } catch (IllegalArgumentException e) {
            resultado("Bloqueio de locação com zero dias",
                    carro.getDisponibilidade()
                            && locadora.quantidadeLocacoes() == 0);

        } catch (VeiculoIndisponivelException e) {
            resultado("Bloqueio de locação com zero dias", false);
        }
    }

    // CT07 - Devolução

    public static void testarCT07() {
        System.out.println("\nCT07 - DEVOLUCAO DE VEICULO");

        Locadora locadora = new Locadora();

        Cliente cliente = new Cliente(
                1, "12345678900", "Carlos");

        Veiculo carro = new Carro(
                "Gol", "ABC1234", 100);

        try {
            Locacao locacao =
                    locadora.registrarLocacao(cliente, carro, 2);

            locadora.devolverLocacao(locacao);

            resultado("Devolução e liberação do veículo",
                    !locacao.isAtiva()
                            && carro.getDisponibilidade());

        } catch (VeiculoIndisponivelException e) {
            resultado("Devolução e liberação do veículo", false);
        }
    }

    // CT08 - Devolução sem locação ativa

    public static void testarCT08() {
        System.out.println("\nCT08 - DEVOLUCAO SEM LOCACAO ATIVA");

        Locadora locadora = new Locadora();

        Cliente cliente = new Cliente(
                1, "12345678900", "Carlos");

        Veiculo carro = new Carro(
                "Gol", "ABC1234", 100);

        try {
            Locacao locacao =
                    locadora.registrarLocacao(cliente, carro, 2);

            locadora.devolverLocacao(locacao);

            try {
                locadora.devolverLocacao(locacao);
                resultado("Bloqueio de segunda devolução", false);

            } catch (IllegalStateException e) {
                resultado("Bloqueio de segunda devolução", true);
            }

        } catch (VeiculoIndisponivelException e) {
            resultado("Preparação do teste", false);
        }
    }

    // Verificação complementar - Diária inválida

    public static void testarDiariaInvalida() {
        System.out.println("\nVALIDACAO - DIARIA INVALIDA");

        try {
            new Carro("Gol", "ABC1234", 0);
            resultado("Bloqueio de diária zero", false);

        } catch (IllegalArgumentException e) {
            resultado("Bloqueio de diária zero", true);
        }

        try {
            new Carro("Gol", "XYZ5678", -100);
            resultado("Bloqueio de diária negativa", false);

        } catch (IllegalArgumentException e) {
            resultado("Bloqueio de diária negativa", true);
        }
    }

    // Verificação complementar - Placa inválida

    public static void testarPlacaInvalida() {
        System.out.println("\nVALIDACAO - PLACA INVALIDA");

        try {
            new Carro("Gol", "1234567", 100);
            resultado("Bloqueio de placa inválida", false);

        } catch (IllegalArgumentException e) {
            resultado("Bloqueio de placa inválida", true);
        }
    }

    // Verificação complementar - Cliente nulo

    public static void testarClienteNulo() {
        System.out.println("\nVALIDACAO - CLIENTE NULO");

        Locadora locadora = new Locadora();
        Veiculo carro = new Carro("Gol", "ABC1234", 100);

        try {
            locadora.registrarLocacao(null, carro, 2);
            resultado("Bloqueio de cliente nulo", false);

        } catch (IllegalArgumentException e) {
            resultado("Bloqueio de cliente nulo",
                    locadora.quantidadeLocacoes() == 0);

        } catch (VeiculoIndisponivelException e) {
            resultado("Bloqueio de cliente nulo", false);
        }
    }

    // Verificação complementar - Veículo nulo

    public static void testarVeiculoNulo() {
        System.out.println("\nVALIDACAO - VEICULO NULO");

        Locadora locadora = new Locadora();

        Cliente cliente = new Cliente(
                1, "12345678900", "Carlos");

        try {
            locadora.registrarLocacao(cliente, null, 2);
            resultado("Bloqueio de veículo nulo", false);

        } catch (IllegalArgumentException e) {
            resultado("Bloqueio de veículo nulo",
                    locadora.quantidadeLocacoes() == 0);

        } catch (VeiculoIndisponivelException e) {
            resultado("Bloqueio de veículo nulo", false);
        }
    }

    // Verificação complementar - ID inválido

    public static void testarIdInvalido() {
        System.out.println("\nVALIDACAO - ID INVALIDO");

        Locadora locadora = new Locadora();

        try {
            locadora.adicionar(0, "12345678900", "Carlos");
            resultado("Bloqueio de ID zero", false);

        } catch (IllegalArgumentException e) {
            resultado("Bloqueio de ID zero", true);
        }
    }

    // Verificação complementar - ID duplicado

    public static void testarIdDuplicado() {
        System.out.println("\nVALIDACAO - ID DUPLICADO");

        Locadora locadora = new Locadora();

        try {
            locadora.adicionar(1, "12345678900", "Carlos");
            locadora.adicionar(1, "98765432100", "Mariana");

            resultado("Bloqueio de ID duplicado", false);

        } catch (IllegalArgumentException e) {
            resultado("Bloqueio de ID duplicado",
                    locadora.listar().size() == 1);
        }
    }

    // Verificação complementar - CPF inválido

    public static void testarCpfInvalido() {
        System.out.println("\nVALIDACAO - CPF INVALIDO");

        Locadora locadora = new Locadora();

        try {
            locadora.adicionar(1, "12345", "Carlos");
            resultado("Bloqueio de CPF inválido", false);

        } catch (IllegalArgumentException e) {
            resultado("Bloqueio de CPF inválido", true);
        }
    }

    // Verificação complementar - CPF duplicado

    public static void testarCpfDuplicado() {
        System.out.println("\nVALIDACAO - CPF DUPLICADO");

        Locadora locadora = new Locadora();

        try {
            locadora.adicionar(1, "12345678900", "Carlos");
            locadora.adicionar(2, "12345678900", "Mariana");

            resultado("Bloqueio de CPF duplicado", false);

        } catch (IllegalArgumentException e) {
            resultado("Bloqueio de CPF duplicado",
                    locadora.listar().size() == 1);
        }
    }
}

