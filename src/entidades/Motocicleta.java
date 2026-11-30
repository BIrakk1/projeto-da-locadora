package SubAplications;

public class Motocicleta extends Aplications.Veiculo{
    private static final int DiasDoDesconto = 7;
    private static final double Desc = 0.10;

    public Motocicleta(String modelo, String placa, double valorDiaria){
        super(modelo, placa, valorDiaria);
    }

    @Override
    public double calcularValorLocacao(int dias){
        double total = valorDiaria * dias;

        if(dias >= DiasDoDesconto){
            total = total - (total * Desc);
        }
        return total;
    }
}
