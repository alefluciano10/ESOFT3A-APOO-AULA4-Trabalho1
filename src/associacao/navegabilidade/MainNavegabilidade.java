package associacao.navegabilidade;

public class MainNavegabilidade {

    public static void main(String[] args) {

        Cliente cliente = new Cliente("Pedro");
        ContaBancaria conta = new ContaBancaria(12345, cliente);

        conta.mostrarDados();
    }
}