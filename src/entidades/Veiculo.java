package entidades;
import interfaces.Calculavel;

public abstract class Veiculo  implements Calculavel {
    protected String placa, modelo;
    protected double valorDiaria;
    protected boolean disponibilidade;

    public static String normalizarPlaca(String placa) {
        if (placa == null) {
            return "";
        }
        return placa.replace("-", "").trim().toUpperCase();
    }

    public static boolean validarPlaca(String placa) {
        if (placa == null || placa.isBlank()) {
            return false;
        }
        String placanormalizada = normalizarPlaca(placa);
        return placanormalizada.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}");
    }

    public Veiculo(String modelo, String placa, double valorDiaria) {
        if (modelo == null || modelo.isEmpty() || valorDiaria <= 0) {
            throw new IllegalArgumentException();
        } else if (!validarPlaca(placa)){
            throw new  IllegalArgumentException("Placa inválida!");
        }
        this.placa = normalizarPlaca(placa);
        this.modelo = modelo;
        this.valorDiaria = valorDiaria;
        this.disponibilidade = true;
    }

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }
    public boolean getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    @Override
    public abstract double calcularValorLocacao(int dias);
}