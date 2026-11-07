package b02_oop.day02_inheritance_polymorphism.task04_payment_processing;

public class CardPayment extends AbstractPaymentMethod {

    public CardPayment(String accountId) {
        super(accountId);
    }

    @Override
    public boolean pay(double amount) {
        if (isValidAmount(amount) && amount <= 100000) {
            System.out.println("Оплата картой прошла успешно!");
        } else {
            System.out.println("Неверное значение!");
            return false;
        }
        return true;
    }

    @Override
    public String getName() {
        return "Card";
    }

}
