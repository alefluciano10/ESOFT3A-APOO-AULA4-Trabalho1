package associacao.multipla;

public class MainMultipla {

    public static void main(String[] args) {

        Professor prof = new Professor("Marcos");
        Disciplina disc = new Disciplina("Programação", prof);
        Estudante est = new Estudante("Ana");

        est.estudar(disc);
    }
}