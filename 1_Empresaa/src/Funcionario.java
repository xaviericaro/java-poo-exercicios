public class Funcionario implements Pagamento {
    protected String nome;
    protected String cargo;
    protected double salario;
    protected String cpf;
    protected String departamento;

    public Funcionario(String nome, String cargo, double salario, String cpf, String departamento) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.cpf = cpf;
        this.departamento = departamento;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento base do funcionario: " + nome + " | Salario: R$" + salario);
    }
}

class Gerente extends Funcionario {
    public Gerente(String nome, String cargo,double salario, String cpf, String departamento) {
        super(nome, "Gerente", salario, cpf, departamento);
    }

    @Override
    public void processarPagamento() {
        double bonus = salario * 0.20;
        double total = salario + bonus;
        System.out.println("Pagamento do gerente " + nome + " | Salario base: R$" + salario + " | Bonus: R$" + bonus + " | Total: R$" + total);
    }
}

class Vendedor extends Funcionario {
    public Vendedor(String nome, String cargo, double salario, String cpf, String departamento) {
        super(nome, "Vendedor", salario, cpf, departamento);
    }

    @Override
    public void processarPagamento() {
        double bonus = salario * 0.10;
        double total = salario + bonus;
        System.out.println("Pagamento do vendedor " + nome + " | Salario base: R$" + salario + " | Bonus: R$" + bonus + " | Total: R$" + total);
    }
}
