class TesteFuncionarios {
    public static void main(String[] args) {

        Funcionarios f1 = new Funcionarios("Joao", 2500);
        Funcionarios f2 = new Funcionarios("Maria", 2000);

        Gerente g1 = new Gerente("Carlos", 5000, "Financeiro");
        Gerente g2 = new Gerente("Ana", 2000,"RH");

        System.out.println("Funcionario 1: " + f1.nome + " - Salario: " + f1.salario);
        System.out.println("Funcionario 2: " + f2.nome + " - Salario: " + f2.salario);

        System.out.println("Gerente 1: " + g1.nome + " - Dep.: " + g1.departamentoGerente + " - Salario: " + g1.salario);
        System.out.println("Gerente 2: " + g2.nome + " - Dep.: " + g2.departamentoGerente + " - Salario: " + g2.salario);
    }
}