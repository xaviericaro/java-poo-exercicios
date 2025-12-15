class Forma {
    private String cor;
    private double espessura;
    private double area;
    private double perimetro;
    private String tipo;
    
    public Forma(String cor, double espessura, double area, double perimetro, String tipo) {
        this.cor = cor;
        this.espessura = espessura;
        this.area = area;
        this.perimetro = perimetro;
        this.tipo = tipo;
    }

    public void desenhar() {
        System.out.println("Desenhando uma forma...");
    }
}

class Circulo extends Forma {

    public Circulo(String cor, double espessura, double area, double perimetro) {
        super(cor, espessura, area, perimetro, "Circulo");
    }

    @Override
    public void desenhar() {
        System.out.println("Desenhando um circulo...");
    }
}

class Quadrado extends Forma {

    public Quadrado(String cor, double espessura, double area, double perimetro) {
        super(cor, espessura, area, perimetro, "Quadrado");
    }

    @Override
    public void desenhar() {
        System.out.println("Desenhando um quadrado...");
    }
}
