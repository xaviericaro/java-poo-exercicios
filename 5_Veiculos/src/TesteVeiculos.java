class TesteVeiculos {
    public static void main(String[] args) {

        Carro c = new Carro("Honda", "Civic", 2020, "Preto");
        c.informacoes();
        c.mover();
        c.parar();
        c.abrirPorta();

        System.out.println("---------------------------");

        Moto m = new Moto("Yamaha", "MT-07", 2022, "Azul");
        m.informacoes();
        m.mover();
        m.empinar();
        m.parar();
    }
}

