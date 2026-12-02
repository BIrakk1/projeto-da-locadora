package entidades;

public class Motocicleta extends entidades.Veiculo{
    private static final int diasDesconto = 7;
    private static final double desconto = 0.10;
    public Motocicleta(String modelo, String placa, double valorDiaria){
        super(modelo, placa, valorDiaria);
    }

    @Override
    public double calcularValorLocacao(int dias){
        double total = valorDiaria * dias;
        if(dias >= diasDesconto){
            total -= total * desconto;
        }
        return total;
    }
}
