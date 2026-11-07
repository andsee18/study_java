package b02_oop.day02_inheritance_polymorphism.task04_payment_processing;

public class CryptoPayment extends AbstractPaymentMethod {

    public CryptoPayment(String accountId) {
        super(accountId);
    }

    @Override
    public boolean pay(double amount) {
        if (isValidAmount(amount) && amount > 1000) {
            System.out.println("Оплата криптой прошла успешно!");
        } else {
            System.out.println("Неверное значение!");
            return false;
        }
        return true;
    }

    @Override
    public String getName() {
        return "CryptoPayment";
    }
}
