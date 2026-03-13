package associacao.cardinalidade;

import java.util.ArrayList;

public class Empresa {

    private String nome;
    private ArrayList<Funcionario> funcionarios = new ArrayList<>();

    public Empresa(String nome) {
        this.nome = nome;
    }

    public void adicionarFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
    }

    public void listarFuncionarios() {

        System.out.println("Funcionários da empresa " + nome + ":");

        for (Funcionario f : funcionarios) {
            System.out.println("- " + f.getNome());
        }
    }
}