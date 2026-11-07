package b02_oop.day02_inheritance_polymorphism.task04_payment_processing;

public interface PaymentMethod {
    boolean pay(double amount);

    String getName();

    default void printReceipt(double amount) {
        System.out.println(getName() + " : " + amount);
    }

    static boolean isValidAmount(double amount) {
        return amount > 0;
    }
}
