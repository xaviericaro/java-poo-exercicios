public class Funcionarios {
    String nome;
    double salario;
    String cpf;
    String cargo;
    String departamento;

    public Funcionarios(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public Funcionarios(String nome) {
        this.nome = nome;
        this.salario = 0; 
    }
}

class Gerente extends Funcionarios {
    String departamentoGerente;

    public Gerente(String nome, double salario, String departamentoGerente) {
        super(nome, salario);
        this.departamentoGerente = departamentoGerente;
    }

    public Gerente(String nome, String departamentoGerente) {
        super(nome);
        this.departamentoGerente = departamentoGerente;
    }
}
