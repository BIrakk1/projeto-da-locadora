package Aplications;

public abstract class Veiculo {
    protected String modelo;
    protected String placa;
    protected double valorDiaria;


    public Veiculo(String modelo, String placa, double valorDiaria){
        this.modelo = modelo;
        this.placa = placa;
        this.valorDiaria = valorDiaria;
    }

    public String getModelo(){
        return modelo;
    }
    public String getPlaca(){
        return placa;
    }
    public double getValorDiaria() {
        return valorDiaria;
    }

    public abstract double calcularValorLocacao(int dias);

}
