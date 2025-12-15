class TesteEscola {
    public static void main(String[] args) {

        Professor prof = new Professor("Lucas", 3500, "Manha", "Matematica");
        Coordenador coord = new Coordenador("Jessica", 5000, "Tarde", "Pedagogico");

        prof.trabalhar();
        prof.corrigirProvas();
        prof.descansar();

        System.out.println("----------------");

        coord.trabalhar();
        coord.planejarEventos();
        coord.descansar();
    }
}
