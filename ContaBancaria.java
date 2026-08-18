public class ContaBancaria {

    //encapsulamento
    private String titular;
    private double saldo;
    private double limite;

    //metodo construtor
    public ContaBancaria(String titular, double limite) {
        this.titular = titular;
        this.limite = limite;
        this.saldo = 0.0;
    }

    //sistema deposito
    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        } else {
            IO.println("Houve um erro, tente novamente!.");
        }
    }

    //sistema de saque
    public void sacar(double valor) {
        if (valor <= 0) {
            IO.println("Houve um erro, tente novamente!");
            return;
        }

        double saldoDisponivel = this.saldo + this.limite;

        if (valor <= saldoDisponivel) {
            this.saldo -= valor;
        } else {
            IO.println("Erro: Saldo e limite insuficientes.");
        }
    }
    public double getSaldo() {
        return this.saldo;
    }

    public String getTitular() {
        return this.titular;
    }

    public double getLimite() {
        return this.limite;
    }
}