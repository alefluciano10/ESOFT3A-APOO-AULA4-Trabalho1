package associacao.navegabilidade;

public class ContaBancaria {

    private int numero;
    private Cliente cliente;

    public ContaBancaria(int numero, Cliente cliente) {
        this.numero = numero;
        this.cliente = cliente;
    }

    public void mostrarDados() {
        System.out.println("Conta: " + numero);
        System.out.println("Cliente: " + cliente.getNome());
    }
}