class ContaBancaria {
    String titular;
    String numeroConta;
    double saldo;
    String agencia;
    String tipoConta;

  
    public ContaBancaria(String titular, String numeroConta, String agencia, String tipoConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.tipoConta = tipoConta;
        this.saldo = 0;
    }

    public ContaBancaria(String titular, String numeroConta, String agencia, String tipoConta, double saldoInicial) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.tipoConta = tipoConta;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Deposito de R$" + valor + " realizado. Saldo atual: R$" + saldo);
    }

    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado. Saldo atual: R$" + saldo);
        } else {
            System.out.println("Saldo insuficiente para saque de R$" + valor);
        }
    }

    public void consultarSaldo() {
        System.out.println("Saldo da conta de " + titular + ": R$" + saldo);
    }
}


class ContaCorrente extends ContaBancaria {

    public ContaCorrente(String titular, String numeroConta, String agencia) {
        super(titular, numeroConta, agencia, "Conta Corrente");
    }

    @Override
    public void sacar(double valor) {
        double taxa = valor * 0.02;
        double valorTotal = valor + taxa;
        if (valorTotal <= saldo) {
            saldo -= valorTotal;
            System.out.println("Saque de R$" + valor + " + Taxa de R$" + taxa + " realizado. Saldo atual: R$" + saldo);
        } else {
            System.out.println("Saldo insuficiente para saque com taxa de 2%.");
        }
    }
}


class ContaPoupanca extends ContaBancaria {

    public ContaPoupanca(String titular, String numeroConta, String agencia) {
        super(titular, numeroConta, agencia, "Conta Poupanca");
    }

    @Override
    public void depositar(double valor) {
        double juros = valor * 0.005;
        saldo += valor + juros;
        System.out.println("Deposito de R$" + valor + " + Juros de R$" + juros + " realizado. Saldo atual: R$" + saldo);
    }
}