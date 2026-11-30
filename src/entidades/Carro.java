package entidades;

import java.util.Locale;

public class Carro extends entidades.Veiculo{
    private static final double taxaFixa = 40.00;

    public Carro(String modelo, String placa, double valorDiaria){
        super(modelo, placa.toUpperCase(), valorDiaria);
    }

    @Override
    public double calcularValorLocacao(int dias){
        return (valorDiaria * dias) + taxaFixa;
    }
}
