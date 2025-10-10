package Questao2;

public class BankSlipPayment implements IPayment {
    @Override
    public void processPayment(double value) {
        System.out.println("Pagamento via Boleto no valor de R$" + value + " foi aprovado!");
    }
}
