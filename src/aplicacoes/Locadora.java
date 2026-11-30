package aplicacoes;
import entidades.Veiculo;
import excecoes.VeiculoJaCadastradoException;
import java.util.ArrayList;
public class Locadora {
    private ArrayList<Veiculo> veiculos =  new ArrayList<>();

    public void cadastroVeiculo(Veiculo a) throws VeiculoJaCadastradoException{
        if (buscarPlaca(a.getPlaca()) != null){
            throw new VeiculoJaCadastradoException("Veiculo ja cadastrado!");
        }
        veiculos.add(a);
    }
    public Veiculo buscarPlaca(String placa) {
        for (Veiculo a : veiculos) {
            if (a.getPlaca().equals(placa)) {
                return a;
            }
        }
        return null;
    }

    public void listarVeiculos(){
        for (Veiculo a : veiculos) {
            IO.println("Modelo: " + a.getModelo() +
                    "\nPlaca: " + a.getPlaca() +
                    "\nValor da diária: " + a.getValorDiaria());
            if (a.getDisponibilidade()){
                IO.println("Veiculo disponivel");
            } else{
                IO.println("Veiculo indisponivel");
            }
        }
    }

}