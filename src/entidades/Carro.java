package Entities;

public class Carro extends Aplications.Veiculo{
    private static final double TaxaFixa = 40.00;

    public Carro(String modelo, String placa, double valorDiaria){
        super(modelo, placa, valorDiaria);
    }

    @Override
    public double calcularValorLocacao(int dias){
        return (valorDiaria * dias) + TaxaFixa;
    }
}
