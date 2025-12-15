class TestePessoa {
    public static void main(String[] args) {

        Pessoa p = new Pessoa("Carlos", 40, "123.456.789-10", "Rua A, 100", "99999-0000");
        Aluno a = new Aluno("Lucas", 17, "987.654.321-00", "Rua B, 200", "98888-1111");

        p.cumprimentar();
        System.out.println("----------------");

        a.cumprimentar();
        a.cumprimentar("Maria");
    }
}