package associacao.multipla;

public class Estudante {

    private String nome;

    public Estudante(String nome) {
        this.nome = nome;
    }

    public void estudar(Disciplina disciplina) {
        System.out.println(nome + " estuda " +
                disciplina.getNome() +
                " com o professor " +
                disciplina.getProfessor().getNome());
    }
}