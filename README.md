Desafio: Conta Bancaria com Encapsulamento
Este projeto demonstra a implementacao de uma classe em Java voltada para a gestao de contas bancarias, aplicando o conceito de encapsulamento da Programacao Orientada a Objetos para proteger os dados do cliente.

Funcionalidades e Regras de Negocio
Protecao de Dados: Os atributos titular, saldo e limite sao privados (private), impedindo o acesso ou modificacao direta por classes externas.

Saldo Inicial: Toda nova conta e criada com o saldo zerado (0.0).

Consulta de Dados: Nao existe um metodo setSaldo(). A leitura dos valores e feita exclusivamente atraves de metodos de consulta (getSaldo(), getTitular(), getLimite()).

Deposito Seguro: O metodo depositar valida o valor recebido e aceita apenas quantias maiores que zero.

Saque com Limite Extra: O metodo sacar verifica se o valor solicitado e valido e se esta dentro do saldo disponivel somado ao limite de credito da conta. Caso o valor exceda essa soma, a operacao e recusada para evitar saldo negativo desproporcional.

Como Funciona
Criacao da Conta: Ao instanciar a classe ContaBancaria, e necessario informar o nome do titular e o limite de credito desejado.

Realizando Depositos: Chama-se o metodo depositar passando o valor desejado. Se o valor for positivo, ele e somado ao saldo atual.

Realizando Saques: Ao chamar o metodo sacar, o sistema verifica se a soma do saldo atual com o limite suporta o valor solicitado. Se aprovado, o valor e subtraido do saldo.

Verificacao de Saldo: A qualquer momento, o saldo atualizado pode ser consultado chamando o metodo getSaldo().
