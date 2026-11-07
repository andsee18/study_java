package b02_oop.day02_inheritance_polymorphism.task04_payment_processing;

public abstract class AbstractPaymentMethod implements PaymentMethod {
    private String accountId;

    public AbstractPaymentMethod(String accountId) {
        if (accountId == null || accountId.trim().isEmpty()) {
            throw new IllegalArgumentException("Пустой id запрещён!");
        }
        this.accountId = accountId;
    }

    protected String getAccountId() {
        return accountId;
    }

    protected boolean isValidAmount(double amount) {
        return PaymentMethod.isValidAmount(amount);
    }

}
