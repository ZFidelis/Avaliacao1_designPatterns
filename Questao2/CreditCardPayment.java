package Questao2;

public class CreditCardPayment implements IPayment{

    @Override
    public void processPayment(double value) {
        System.out.println("Pagamento via Cartao de Credito no valor de R$" + value + " foi aprovado!");
    }
}
