package Bancario;

	import java.util.Scanner; 
	public class Principal {
   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       acessarConta(scanner);
       scanner.close();
   }
   public static void acessarConta(Scanner scanner) {
       float saldo = 0;
       int senha = 0;
       int transacao = 0;
       boolean autenticado = false;
       for (int i = 1; i <= 3; i++) {
           System.out.println("Digite a sua senha:");
           senha = scanner.nextInt();
           if (senha != 123) {
               System.out.println("Senha errada (" + i + "/3)");
           } else {
               autenticado = true;
               break;
           }
       }
       if (!autenticado) {
           System.out.println("Acesso bloqueado. Muitas tentativas inválidas.");
           return;
       }
       while (transacao != 4) {
           System.out.println("Qual será a transação? Digite a opção:");
           System.out.println("1 - Consultar saldo");
           System.out.println("2 - Depósito");
           System.out.println("3 - Saque");
           System.out.println("4 - Sair");
           transacao = scanner.nextInt();
           if (transacao == 1) {
               consultarSaldo(saldo);
           } else if (transacao == 2) {
               saldo = depositar(scanner, saldo);
           } else if (transacao == 3) {
               saldo = sacar(scanner, saldo);
           } else if (transacao == 4) {
               System.out.println("Obrigado e volte sempre!");
           } else {
               System.out.println("Opção inválida!");
           }
       }
   }
   public static void consultarSaldo(float saldo) {
       System.out.println("Esse é o seu saldo: R$ " + saldo);
   }
   public static float depositar(Scanner scanner, float saldo) {
       System.out.println("Digite o valor do depósito:");
       float valor = scanner.nextFloat();
       if (valor <= 0) {
           System.out.println("Valor inválido para depósito!");
       } else {
           saldo += valor;
           System.out.println("Depósito realizado com sucesso!");
       }
       return saldo;
   }
   public static float sacar(Scanner scanner, float saldo) {
       System.out.println("Digite o valor do saque:");
       float valor = scanner.nextFloat();
       if (valor <= 0 || valor > saldo) {
           System.out.println("Valor inválido ou saldo insuficiente!");
       } else {
           saldo -= valor;
           System.out.println("Saque realizado. Retire o dinheiro.");
       }
       return saldo;
   }
}