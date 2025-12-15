class FuncionarioEscola {
    String nome;
    String cargo;
    double salario;
    String turno;
    String departamento;

    public FuncionarioEscola(String nome, String cargo, double salario, String turno, String departamento) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.turno = turno;
        this.departamento = departamento;
    }

    public void trabalhar() {
        System.out.println(nome + " esta trabalhando na escola...");
    }

    public void descansar() {
        System.out.println(nome + " esta descansando depois do caos.");
    }
}


class Professor extends FuncionarioEscola {

    public Professor(String nome, double salario, String turno, String departamento) {
        super(nome, "Professor", salario, turno, departamento);
    }

    @Override
    public void trabalhar() {
        System.out.println(nome + " esta dando aula e tentando manter a sala em ordem.");
    }

    public void corrigirProvas() {
        System.out.println(nome + " esta corrigindo provas e perdendo a sanidade.");
    }
}


class Coordenador extends FuncionarioEscola {

    public Coordenador(String nome, double salario, String turno, String departamento) {
        super(nome, "Coordenador", salario, turno, departamento);
    }

    @Override
    public void trabalhar() {
        System.out.println(nome + " esta organizando reunioes.");
    }

    public void planejarEventos() {
        System.out.println(nome + " esta planejando eventos da escola.");
    }
}