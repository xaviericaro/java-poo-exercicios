class Pessoa {
    String nome;
    int idade;
    String cpf;
    String endereco;
    String telefone;

    public Pessoa(String nome, int idade, String cpf, String endereco, String telefone) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public void cumprimentar() {
        System.out.println("Ola! Meu nome e " + nome + ".");
    }
}

class Aluno extends Pessoa {

    public Aluno(String nome, int idade, String cpf, String endereco, String telefone) {
        super(nome, idade, cpf, endereco, telefone);
    }

    @Override
    public void cumprimentar() {
        System.out.println("Eu sou o aluno " + nome + ". Tudo bem?");
    }

    public void cumprimentar(String pessoa) {
        System.out.println("Ola, " + pessoa + "! Aqui e o aluno " + nome + ".");
    }
}
