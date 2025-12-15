class Produto {
    String nome;
    double preco;
    String codigo;
    int estoque;
    String categoria;

    public Produto(String nome, double preco, String codigo, int estoque, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.codigo = codigo;
        this.estoque = estoque;
        this.categoria = categoria;
    }

    public void vender(int quantidade) {
        if (quantidade <= estoque) {
            estoque -= quantidade;
            System.out.println(quantidade + " unidade(s) vendida(s) de " + nome);
        } else {
            System.out.println("Estoque insuficiente de " + nome);
        }
    }

    public void repor(int quantidade) {
        estoque += quantidade;
        System.out.println(quantidade + " unidade(s) reposta(s) de " + nome);
    }

    public void informacoes() {
        System.out.println("Produto: " + nome + " | Categoria: " + categoria + " | Preco: R$" + preco + " | codigo: " + codigo + " | Estoque: " + estoque);
    }
}


class Livro extends Produto {
    String autor;

    public Livro(String nome, double preco, String codigo, int estoque, String autor) {
        super(nome, preco, codigo, estoque, "Livro");
        this.autor = autor;
    }

    @Override
    public void informacoes() {
        System.out.println("Livro: " + nome + " | Autor: " + autor + " | Preco: R$" + preco + " | Codigo: " + codigo + " | Estoque: " + estoque);
    }
}
    

class Eletronico extends Produto {
    int garantia; 

    public Eletronico(String nome, double preco, String codigo, int estoque, int garantia) {
        super(nome, preco, codigo, estoque, "Eletronico");
        this.garantia = garantia;
    }

    @Override
    public void informacoes() {
        System.out.println("Eletronico: " + nome + " | Garantia: " + garantia + " meses" + " | Preco: R$" + preco + " | codigo: " + codigo + " | Estoque: " + estoque);
    }
}