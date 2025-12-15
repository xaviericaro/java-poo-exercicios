public class Roupa {
    String tipo;
    String tamanho;
    String cor;
    double preco;
    int estoque;

    public Roupa(String tipo, String tamanho, String cor, double preco, int estoque) {
        this.tipo = tipo;
        this.tamanho = tamanho;
        this.cor = cor;
        this.preco = preco;
        this.estoque = estoque;
    }

    public void vender(int quantidade) {
        if (quantidade <= estoque) {
            estoque -= quantidade;
            System.out.println(quantidade + " unidade(s) vendida(s).");
        } else {
            System.out.println("Estoque insuficiente.");
        }
    }

    public void vender(int quantidade, String cliente) {
        if (quantidade <= estoque) {
            estoque -= quantidade;
            System.out.println(quantidade + " unidade(s) vendida(s) para " + cliente + ".");
        } else {
            System.out.println("Sem estoque pra atender " + cliente + ".");
        }
    }

    public void informacoes() {
        System.out.println("Tipo: " + tipo + ", Tamanho: " + tamanho + ", Cor: " + cor + ", Preco: R$" + preco + ", Estoque: " + estoque);
    }
}

class Camisa extends Roupa {

    public Camisa(String tamanho, String cor, double preco, int estoque) {
        super("Camisa", tamanho, cor, preco, estoque);
    }

    @Override
    public void informacoes() {
        System.out.println("Camisa | Tamanho: " + tamanho + " | Cor: " + cor + " | Preco: R$" + preco + " | Estoque: " + estoque);
    }
}


class Calca extends Roupa {

    public Calca(String tamanho, String cor, double preco, int estoque) {
        super("Calca", tamanho, cor, preco, estoque);
    }

    @Override
    public void informacoes() {
        System.out.println("Calca | Tamanho: " + tamanho + " | Cor: " + cor + " | Preco: R$" + preco + " | Estoque: " + estoque);
    }
}
