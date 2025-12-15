class TesteProdutos {
    public static void main(String[] args) {

        Produto p1 = new Livro("Java para Sobreviventes", 89.90, "L001", 10, "Ze Compilador");
        Produto p2 = new Eletronico("Fone Gamer", 199.90, "E001", 5, 12);
        Produto p3 = new Livro("Algoritmos", 99.90, "L002", 0, "Ze Einsten");

        p1.informacoes();
        p2.informacoes();
        p3.informacoes();

        System.out.println("----------------");

        p1.vender(2);
        p2.repor(3);
        p3.vender(1);

        System.out.println("----------------");

        p1.informacoes();
        p2.informacoes();
        p3.informacoes();
    }
}
