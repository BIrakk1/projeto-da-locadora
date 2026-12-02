package entidades;
public class Carro extends entidades.Veiculo{
    private static final double taxa = 40.00;
    public Carro(String modelo, String placa, double valorDiaria){
        super(modelo, placa, valorDiaria);
    }

    @Override
    public double calcularValorLocacao(int dias){
        return (valorDiaria * dias) + taxa;
    }
}
