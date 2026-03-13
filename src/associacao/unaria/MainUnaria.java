package associacao.unaria;

public class MainUnaria {

    public static void main(String[] args) {

        Pessoa p1 = new Pessoa("Carlos");
        Pessoa p2 = new Pessoa("João");

        p1.adicionarAmigo(p2);

        p1.mostrarAmigo();
    }
}