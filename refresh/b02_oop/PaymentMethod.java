package b02_oop;

public interface PaymentMethod {
    boolean pay(double amount);

    String getName();

    void printReceipt(double amount);

    boolean isValidAmount(double amount);
}
