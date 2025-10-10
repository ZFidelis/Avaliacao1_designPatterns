package Questao2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor do pagamento: R$ ");
        double value = scanner.nextDouble();

        System.out.println("\nSelecione o tipo de pagamento:");
        System.out.println("1. PIX");
        System.out.println("2. Cartão de Crédito");
        System.out.println("3. Boleto");

        System.out.print("Opção: ");
        int choice = scanner.nextInt();

        String paymentType = "";
        switch (choice) {
            case 1:
                paymentType = "pix";
                break;
            case 2:
                paymentType = "creditcard";
                break;
            case 3:
                paymentType = "bakslip";
                break;
            default:
                System.out.println("Opção inválida. Encerrando o programa.");
                scanner.close();
                return;
        }

        IPayment payment = PaymentFactory.createPayment(paymentType);
        payment.processPayment(value);

        scanner.close();
    }
}
