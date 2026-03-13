package associacao.cardinalidade;

public class MainCardinalidade {

    public static void main(String[] args) {

        Empresa empresa = new Empresa("TechSoft");

        empresa.adicionarFuncionario(new Funcionario("Lucas"));
        empresa.adicionarFuncionario(new Funcionario("Mariana"));

        empresa.listarFuncionarios();
    }
}