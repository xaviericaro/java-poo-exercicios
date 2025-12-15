class TesteContaBancaria {
    public static void main(String[] args) {

        ContaCorrente cc = new ContaCorrente("Joao", "12345-6", "Agencia 01");
        cc.depositar(1000);
        cc.sacar(200);
        cc.consultarSaldo();

        System.out.println("----------------");

        ContaPoupanca cp = new ContaPoupanca("Maria", "98765-4", "Agencia 02");
        cp.depositar(500);
        cp.sacar(50);
        cp.consultarSaldo();
    }
}
