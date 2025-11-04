import java.awt.color.ICC_ColorSpace;
import java.sql.SQLOutput;
import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("*********************");
        System.out.println("Dados do cliente: \n");
        String nome = "João Miranda";
        System.out.println("Nome:   " + nome);
        String tipoConta = "Corrente";
        System.out.println("Tipo da conta;   " + tipoConta);
        double saldoConta = 5000;
        System.out.println("Saldo conta:   "+ saldoConta);
        System.out.println("*********************");
        int opcao;
        double valorNovo;
        double valorTranferencia;

        do {
            System.out.println("\nDigite uma opcão:\n ");
            System.out.println("1- Consultar valor ");
            System.out.println("2- Receber valor");
            System.out.println("3- Transferir valor  ");
            System.out.println("4- Sair");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\nSeu saldo atual é: " + saldoConta);
                    break;
                case 2:
                    System.out.println("\nDigite quanto irá receber: ");
                    valorNovo = sc.nextDouble();
                    saldoConta = saldoConta + valorNovo;
                    System.out.println("\nSaldo novo da conta é: " + saldoConta);
                    break;
                case 3:
                    System.out.println("\nDigite valor de transferencia: ");
                    valorTranferencia = sc.nextDouble();
                    if (valorTranferencia > saldoConta){
                        System.out.println("\nValor de tranferencia maior que o saldo");
                        break;
                    } else {
                        saldoConta = saldoConta - valorTranferencia;
                        System.out.println("\nTranferencia realizada com sucesso: ");
                        System.out.println("\nSaldo novo da conta é: " + saldoConta);
                    }
                    break;
                case 4:
                    System.out.println("\nSaindo do programa...");
                    break;
                default:
                    System.out.println("\nOpção inválida. Tente novamente.");
            }
        } while (opcao != 4);

    }

}