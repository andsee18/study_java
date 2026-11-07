package b02_oop.day02_inheritance_polymorphism.task04_payment_processing;

public class SbpPayment extends AbstractPaymentMethod{

    public SbpPayment(String accountId){
        super(accountId);
    }

    @Override
    public boolean pay(double amount) {
        if (isValidAmount(amount)&&amount<=50000){
            System.out.println("Оплата по сбп прошла успешно!");
        } else {
            System.out.println("Неверное значение");
            return false;
        }
        return true;
    }

    @Override
    public String getName() {
        return "Sbp";
    }
}
