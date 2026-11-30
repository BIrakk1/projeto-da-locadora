package aplicacoes;
import entidades.Veiculo;
import excecoes.VeiculoJaCadastradoException;
import java.util.ArrayList;
import entidades.Cliente;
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
     private List<Cliente> clientes = new ArrayList<>();
        private int proximoId = 1;

        public static String cpfNormal(String cpf){
            return cpf.replace(".", "").replace("-", "").trim();
        }
        public static boolean cpfValido(String cpf){
            return cpfNormal(cpf).matches("\\d{11}");
        }
        public boolean idExiste(int id){
            return buscarId(id) != null;
        }
        public boolean cpfExiste(String cpf){
            return buscarCpf(cpf) != null;
        }

        public Cliente adicionar(int id, String cpf, String nome){
            if(id <= 0){
                throw new IllegalArgumentException("O ID tem que ser maior que zero.");
            }
            else if(idExiste(id)){
                throw new IllegalArgumentException("Mude o número do ID, já existe cliente com o mesmo.");
            }
            else if(!cpfValido(String.valueOf(cpf))){
                throw new IllegalArgumentException("O CPF deve ter 11 dígitos");
            }

            String cpfLimpo = cpfNormal(cpf);
            if(cpfExiste(cpfLimpo)){
                throw new IllegalArgumentException("Já existe um cliente com este CPF.");
            }

            Cliente c = new Cliente(id, cpfLimpo, nome);
            clientes.add(c);
            return c;
        }

        public List <Cliente> listar(){
            return clientes;
        }
        public Cliente buscarId(int id){
            for (Cliente c: clientes){
                if(c.getId()== id)
                    return c;
            }
            return null;
        }
        public Cliente buscarCpf(String cpf){
            String cpfLimpo = cpfNormal(cpf);
            for (Cliente c: clientes){
                if(c.getCpf().equals(cpfLimpo))
                    return c;
            }
            return null;
        }

        public boolean remover(int id){
            Cliente c = buscarId(id);
            if(c == null)
                return false;
            clientes.remove(c);
            return true;
        }
} private List<Cliente> clientes = new ArrayList<>();
        private int proximoId = 1;

        public static String cpfNormal(String cpf){
            return cpf.replace(".", "").replace("-", "").trim();
        }
        public static boolean cpfValido(String cpf){
            return cpfNormal(cpf).matches("\\d{11}");
        }
        public boolean idExiste(int id){
            return buscarId(id) != null;
        }
        public boolean cpfExiste(String cpf){
            return buscarCpf(cpf) != null;
        }

        public Cliente adicionar(int id, String cpf, String nome){
            if(id <= 0){
                throw new IllegalArgumentException("O ID tem que ser maior que zero.");
            }
            else if(idExiste(id)){
                throw new IllegalArgumentException("Mude o número do ID, já existe cliente com o mesmo.");
            }
            else if(!cpfValido(String.valueOf(cpf))){
                throw new IllegalArgumentException("O CPF deve ter 11 dígitos");
            }

            String cpfLimpo = cpfNormal(cpf);
            if(cpfExiste(cpfLimpo)){
                throw new IllegalArgumentException("Já existe um cliente com este CPF.");
            }

            Cliente c = new Cliente(id, cpfLimpo, nome);
            clientes.add(c);
            return c;
        }

        public List <Cliente> listar(){
            return clientes;
        }
        public Cliente buscarId(int id){
            for (Cliente c: clientes){
                if(c.getId()== id)
                    return c;
            }
            return null;
        }
        public Cliente buscarCpf(String cpf){
            String cpfLimpo = cpfNormal(cpf);
            for (Cliente c: clientes){
                if(c.getCpf().equals(cpfLimpo))
                    return c;
            }
            return null;
        }

        public boolean remover(int id){
            Cliente c = buscarId(id);
            if(c == null)
                return false;
            clientes.remove(c);
            return true;
        }
}

}
