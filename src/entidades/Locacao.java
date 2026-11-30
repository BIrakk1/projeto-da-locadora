package entidades;


public class Locacao {


    private Cliente cliente;
    private Veiculo veiculo;
    private int diasContratados;
    private double valorTotal;
    private boolean ativa;


    public Locacao(Cliente cliente, Veiculo veiculo, int diasContratados, double valorTotal) {

        if (cliente == null || veiculo == null) {
            throw new IllegalArgumentException("Cliente e veículo são obrigatórios.");
        }

        if (diasContratados <= 0) {
            throw new IllegalArgumentException("Os dias contratados devem ser maiores que zero.");
        }

        if (valorTotal <= 0) {
            throw new IllegalArgumentException("O valor da locação deve ser maior que zero.");
        }

        this.cliente = cliente;
        this.veiculo = veiculo;
        this.diasContratados = diasContratados;
        this.valorTotal = valorTotal;
        this.ativa = true;
    }


    public Cliente getCliente() {
        return cliente;
    }


    public Veiculo getVeiculo() {
        return veiculo;
    }


    public int getDiasContratados() {
        return diasContratados;
    }


    public double getValorTotal() {
        return valorTotal;
    }


    public boolean isAtiva() {
        return ativa;
    }


    public void encerrar() {
        this.ativa = false;
    }
}
