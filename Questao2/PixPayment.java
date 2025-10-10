package Questao2;

public class PixPayment implements IPayment {

    @Override
    public void processPayment(double value) {
        System.out.println("Pagamento via PIX no valor de R$" + value + " foi aprovado!");
    }
    
}
