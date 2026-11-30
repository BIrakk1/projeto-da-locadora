package entidades;

public abstract class Veiculo {
    protected String placa, modelo;
    protected double valorDiaria;
    protected boolean disponibilidade;

    public Veiculo(String modelo, String placa, double valorDiaria){
        if (modelo == null || modelo.isEmpty() || placa == null || placa.isEmpty() || valorDiaria <= 0) {
            throw new IllegalArgumentException();
        }
        this.placa = placa;
        this.modelo = modelo;
        this.valorDiaria = valorDiaria;
        this.disponibilidade = true;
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

    public boolean getDisponibilidade(){
        return disponibilidade;
    }

    public void setDisponibilidade(boolean disponibilidade){
        this.disponibilidade = disponibilidade;
    }

    public abstract double calcularValorLocacao(int dias);

}
