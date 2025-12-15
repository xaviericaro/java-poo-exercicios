public class Veiculo {
    private String marca;
    private String modelo;
    private int ano;
    private String cor;
    private int velocidade;

    public Veiculo(String marca, String modelo, int ano, String cor) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.velocidade = 0;
    }

    public void mover() {
        System.out.println("O veículo está se movendo...");
    }

    public void parar() {
        System.out.println("O veículo parou.");
    }

    public void informacoes() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Ano: " + ano + ", Cor: " + cor);
    }
}

class Carro extends Veiculo {

    public Carro(String marca, String modelo, int ano, String cor) {
        super(marca, modelo, ano, cor);
    }

    @Override
    public void mover() {
        System.out.println("O carro está andando...");
    }

    @Override
    public void parar() {
        System.out.println("O carro parou...");
    }

    public void abrirPorta() {
        System.out.println("Porta aberta.");
    }
}


class Moto extends Veiculo {

    public Moto(String marca, String modelo, int ano, String cor) {
        super(marca, modelo, ano, cor);
    }

    @Override
    public void mover() {
        System.out.println("A moto acelerou.");
    }

    @Override
    public void parar() {
        System.out.println("A moto parou.");
    }

    public void empinar() {
        System.out.println("A moto esta empinando!");
    }
}