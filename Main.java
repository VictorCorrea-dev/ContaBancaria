void main() {

    String nome = IO.readln("Digite o nome do titular: ");
    double limiteInput = Double.parseDouble(IO.readln("Insira o limite do cartão: R$ "));


    ContaBancaria conta = new ContaBancaria(nome, limiteInput);

    IO.println("\n--- Conta criada com sucesso! ---");
    IO.println("Titular: " + conta.getTitular());
    IO.println("Saldo Inicial: R$ " + conta.getSaldo());
    IO.println("Limite: R$ " + conta.getLimite());

    IO.println("\n--- Depositar ---");
    double valorDeposito = Double.parseDouble(IO.readln("Digite o valor que quer depositar: R$ "));
    conta.depositar(valorDeposito);
    IO.println("Saldo atual: R$ " + conta.getSaldo());

    IO.println("\n--- Sacar ---");
    double valorSaque = Double.parseDouble(IO.readln("Digite o valor que deseja sacar: R$ "));
    conta.sacar(valorSaque);
    IO.println("Saldo atual: R$ " + conta.getSaldo());
}