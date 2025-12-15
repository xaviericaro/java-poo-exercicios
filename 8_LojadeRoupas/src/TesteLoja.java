public class TesteLoja {
    public static void main(String[] args) {

        Roupa r1 = new Camisa("M", "Preta", 79.90, 10);
        Roupa r2 = new Calca("42", "Azul", 129.90, 5);
        Roupa r3 = new Calca("42", "Cinza", 129.90, 2);

        r1.informacoes();
        r2.informacoes();
        r3.informacoes();

        System.out.println("-------------------");

        r1.vender(2);
        r2.vender(1, "Joao");
        r3.vender(3, "Lucas");

        System.out.println("-------------------");

        r1.informacoes();
        r2.informacoes();
        r3.informacoes();
    }
}