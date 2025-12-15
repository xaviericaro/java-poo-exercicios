class TesteDisciplinas {
    public static void main(String[] args) {

        DisciplinaPresencial dp = new DisciplinaPresencial("Matematica", "MAT01", 80, "Professor Guanabara");
        DisciplinaOnline do1 = new DisciplinaOnline("Programacao", "PROG01", 60);

        dp.atribuirNota(6.8);
        do1.atribuirNota(6.0);

        dp.informacoes();
        System.out.println("Aprovado? " + (dp.aprovado() ? "SIM" : "NAO"));

        System.out.println("----------------");

        do1.informacoes();
        System.out.println("Aprovado? " + (do1.aprovado() ? "SIM" : "NAO"));
    }
}