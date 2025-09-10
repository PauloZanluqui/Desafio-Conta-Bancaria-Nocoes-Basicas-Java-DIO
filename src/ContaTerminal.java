import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, seja bem-vindo ao Banco DIO!");

        System.out.println("Por favor, digite o número da agência:");
        String numeroAgencia = scanner.nextLine(); 
        
        System.out.println("Por favor, digite o número da conta corrente:");
        int numeroConta = scanner.nextInt();

        scanner.nextLine();

        System.out.println("Por favor, digite o nome do titular da conta:");
        String nomeTitular = scanner.nextLine();

        System.out.println("Por favor, digite o saldo inicial da conta:");
        double saldoInicial = scanner.nextDouble();

        System.out.println("Olá " + nomeTitular + ", obrigado por criar uma conta em nosso banco. "
                + "Sua agência é " + numeroAgencia + ", conta " + numeroConta 
                + " e seu saldo inicial é R$ " + saldoInicial + ".");

        scanner.close();
    }
}
