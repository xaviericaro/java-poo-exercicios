class TesteFormas {
    public static void main(String[] args) {
        Forma f1 = new Circulo("Vermelho", 2.0, 12.5, 10.2);
        Forma f2 = new Quadrado("Azul", 1.5, 16.0, 12.0);

        f1.desenhar();  
        f2.desenhar();  
    }
}