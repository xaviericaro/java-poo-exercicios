public class TestePagamento {
    public static void main(String[] args) {

        Funcionario f = new Funcionario(
                "Carlos", "Assistente", 2000, "111.222.333-44", "Administração");

        Gerente g = new Gerente(
                "Marcos", "Gerente", 5000, "555.666.777-88", "Financeiro");

        Vendedor v = new Vendedor(
                "Julia", "Vendedor",3000, "999.888.777-66", "Vendas");

        System.out.println("---- Pagamentos ----");
        f.processarPagamento();
        g.processarPagamento();
        v.processarPagamento();
    }
}
