package Questao2;

public class PaymentFactory {
    public static IPayment createPayment(String type) {
        switch (type.toLowerCase()) {
            case "pix":
                return new PixPayment();
            case "creditcard":
                return new CreditCardPayment();
            case "bankslip":
                return new BankSlipPayment();
            default:
                throw new IllegalArgumentException("Tipo de pagamento inválido: " + type);
        }
    }
}
