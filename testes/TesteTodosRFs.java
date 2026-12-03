package principal;

import aplicacoes.Locadora;
import entidades.Cliente;
import entidades.Carro;
import entidades.Motocicleta;
import entidades.Veiculo;
import entidades.Locacao;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class TesteTodosRFs {

    private static int aprovados = 0;
    private static int reprovados = 0;

    interface Verificacao {
        boolean executar() throws Exception;
    }

    interface Acao {
        void executar() throws Exception;
    }

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("       TESTES GERAIS DA LOCADORA");
        System.out.println("========================================");

        testar("RF01 - Cadastro de veículo", () -> {
            Locadora l = new Locadora();
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            l.cadastroVeiculo(v);
            return l.buscarPlaca("ABC1234") == v;
        });

        testar("RF01 - Bloqueio de placa duplicada", () -> {
            Locadora l = new Locadora();
            l.cadastroVeiculo(new Carro("Gol", "ABC1234", 100));
            return rejeita(() ->
                    l.cadastroVeiculo(new Carro("Onix", "ABC1234", 120))
            );
        });

        testar("RF01 - Bloqueio de placa inválida", () ->
                rejeita(() -> new Carro("Gol", "123", 100))
        );

        testar("RF01 - Bloqueio de diária zero", () ->
                rejeita(() -> new Carro("Gol", "ABC1234", 0))
        );

        testar("RF01 - Bloqueio de diária negativa", () ->
                rejeita(() -> new Carro("Gol", "ABC1234", -100))
        );

        testar("RF02 - Cadastro de cliente", () -> {
            Locadora l = new Locadora();
            Cliente c = l.adicionar(1, "12345678900", "Carlos");
            return c != null && l.buscarId(1) == c;
        });

        testar("RF02 - Bloqueio de ID duplicado", () -> {
            Locadora l = new Locadora();
            l.adicionar(1, "12345678900", "Carlos");
            return rejeita(() ->
                    l.adicionar(1, "98765432100", "Mariana")
            );
        });

        testar("RF02 - Bloqueio de CPF duplicado", () -> {
            Locadora l = new Locadora();
            l.adicionar(1, "12345678900", "Carlos");
            return rejeita(() ->
                    l.adicionar(2, "12345678900", "Mariana")
            );
        });

        testar("RF02 - Bloqueio de CPF inválido", () -> {
            Locadora l = new Locadora();
            return rejeita(() ->
                    l.adicionar(1, "123", "Carlos")
            );
        });

        testar("RF02 - Bloqueio de ID zero", () -> {
            Locadora l = new Locadora();
            return rejeita(() ->
                    l.adicionar(0, "12345678900", "Carlos")
            );
        });

        testar("RF02 - Bloqueio de nome vazio", () -> {
            Locadora l = new Locadora();
            return rejeita(() ->
                    l.adicionar(1, "12345678900", "")
            );
        });

        testar("RF03 - Consulta de veículo pela placa", () -> {
            Locadora l = new Locadora();
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            l.cadastroVeiculo(v);
            return l.consultarPorPlaca("ABC1234") == v;
        });

        testar("RF03 - Consulta de placa inexistente", () -> {
            Locadora l = new Locadora();
            l.cadastroVeiculo(new Carro("Gol", "ABC1234", 100));
            return l.consultarPorPlaca("XYZ9999") == null;
        });

        testar("RF03 - Listagem de veículos", () -> {
            Locadora l = new Locadora();
            l.cadastroVeiculo(new Carro("Gol", "ABC1234", 100));
            String saida = capturarSaida(() -> l.listarVeiculos());
            return saida.contains("Gol")
                    && saida.contains("ABC1234")
                    && saida.contains("Veiculo disponivel");
        });

        testar("RF04 - Registro de locação", () -> {
            Locadora l = new Locadora();
            Cliente c = l.adicionar(1, "12345678900", "Carlos");
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            l.cadastroVeiculo(v);

            Locacao locacao = l.registrarLocacao(c, v, 2);

            return locacao != null
                    && locacao.getValorTotal() == 240
                    && !v.getDisponibilidade()
                    && l.quantidadeLocacoes() == 1;
        });

        testar("RF04 - Bloqueio de dias iguais a zero", () -> {
            Locadora l = new Locadora();
            Cliente c = l.adicionar(1, "12345678900", "Carlos");
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            l.cadastroVeiculo(v);
            return rejeita(() -> l.registrarLocacao(c, v, 0));
        });

        testar("RF04 - Bloqueio de dias negativos", () -> {
            Locadora l = new Locadora();
            Cliente c = l.adicionar(1, "12345678900", "Carlos");
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            l.cadastroVeiculo(v);
            return rejeita(() -> l.registrarLocacao(c, v, -2));
        });

        testar("RF04 - Bloqueio de cliente nulo", () -> {
            Locadora l = new Locadora();
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            l.cadastroVeiculo(v);
            return rejeita(() -> l.registrarLocacao(null, v, 2));
        });

        testar("RF04 - Bloqueio de veículo nulo", () -> {
            Locadora l = new Locadora();
            Cliente c = l.adicionar(1, "12345678900", "Carlos");
            return rejeita(() -> l.registrarLocacao(c, null, 2));
        });

        testar("RF04 - Bloqueio de veículo indisponível", () -> {
            Locadora l = new Locadora();
            Cliente c = l.adicionar(1, "12345678900", "Carlos");
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            l.cadastroVeiculo(v);

            l.registrarLocacao(c, v, 2);

            return rejeita(() -> l.registrarLocacao(c, v, 3));
        });

        testar("RF04 - Bloqueio de cliente não cadastrado", () -> {
            Locadora l = new Locadora();
            Cliente c = new Cliente(99, "11111111111", "Cliente externo");
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            l.cadastroVeiculo(v);

            return rejeita(() -> l.registrarLocacao(c, v, 2));
        });

        testar("RF04 - Bloqueio de veículo não cadastrado", () -> {
            Locadora l = new Locadora();
            Cliente c = l.adicionar(1, "12345678900", "Carlos");
            Veiculo v = new Carro("Gol", "ABC1234", 100);

            return rejeita(() -> l.registrarLocacao(c, v, 2));
        });

        testar("RF05 - Cálculo de locação de carro", () -> {
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            return Math.abs(v.calcularValorLocacao(2) - 240) < 0.001;
        });

        testar("RF05 - Cálculo de locação de motocicleta", () -> {
            Veiculo v = new Motocicleta("CG 160", "XYZ5678", 100);
            return Math.abs(v.calcularValorLocacao(7) - 630) < 0.001;
        });

        testar("RF06 - Devolução de locação ativa", () -> {
            Locadora l = new Locadora();
            Cliente c = l.adicionar(1, "12345678900", "Carlos");
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            l.cadastroVeiculo(v);

            Locacao locacao = l.registrarLocacao(c, v, 2);
            l.devolverLocacao(locacao);

            return !locacao.isAtiva() && v.getDisponibilidade();
        });

        testar("RF06 - Bloqueio de devolução de locação inexistente", () -> {
            Locadora l = new Locadora();
            Cliente c = new Cliente(1, "12345678900", "Carlos");
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            Locacao locacao = new Locacao(c, v, 2, 240);

            return rejeita(() -> l.devolverLocacao(locacao));
        });

        testar("RF06 - Bloqueio de segunda devolução", () -> {
            Locadora l = new Locadora();
            Cliente c = l.adicionar(1, "12345678900", "Carlos");
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            l.cadastroVeiculo(v);

            Locacao locacao = l.registrarLocacao(c, v, 2);
            l.devolverLocacao(locacao);

            return rejeita(() -> l.devolverLocacao(locacao));
        });

        testar("RF07 - Consulta sem locações", () -> {
            Locadora l = new Locadora();
            String saida = capturarSaida(() -> l.consultarLocacoes());
            return saida.contains("Nenhuma locação cadastrada.");
        });

        testar("RF07 - Consulta dos dados da locação", () -> {
            Locadora l = new Locadora();
            Cliente c = l.adicionar(1, "12345678900", "Carlos");
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            l.cadastroVeiculo(v);
            l.registrarLocacao(c, v, 2);

            String saida = capturarSaida(() -> l.consultarLocacoes());

            return saida.contains("Carlos")
                    && saida.contains("Gol")
                    && saida.contains("ABC1234")
                    && saida.contains("Dias contratados: 2")
                    && saida.contains("R$ 240,00")
                    && saida.contains("Ativa");
        });

        testar("RF07 - Consulta de locação encerrada", () -> {
            Locadora l = new Locadora();
            Cliente c = l.adicionar(1, "12345678900", "Carlos");
            Veiculo v = new Carro("Gol", "ABC1234", 100);
            l.cadastroVeiculo(v);
            Locacao locacao = l.registrarLocacao(c, v, 2);
            l.devolverLocacao(locacao);

            String saida = capturarSaida(() -> l.consultarLocacoes());

            return saida.contains("Encerrada");
        });

        System.out.println("\n========================================");
        System.out.println("           RESULTADO DOS TESTES");
        System.out.println("========================================");
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Reprovados: " + reprovados);
        System.out.println("Total: " + (aprovados + reprovados));
        System.out.println("========================================");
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
            System.out.println("[REPROVADO] " + nome);
            System.out.println("Motivo: " + e.getMessage());
            reprovados++;
        }
    }

    private static boolean rejeita(Acao acao) {
        try {
            acao.executar();
            return false;
        } catch (Exception e) {
            return true;
        }
    }

    private static String capturarSaida(Runnable acao) {
        PrintStream original = System.out;
        ByteArrayOutputStream saida = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(saida));
            acao.run();
        } finally {
            System.setOut(original);
        }

        return saida.toString();
    }
}

