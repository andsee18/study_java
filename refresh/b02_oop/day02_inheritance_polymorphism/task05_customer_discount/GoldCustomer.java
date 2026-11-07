package b02_oop.day02_inheritance_polymorphism.task05_customer_discount;

public class GoldCustomer extends Customer implements BonusProgram {

    public GoldCustomer(String name) {
        super(name);
    }

    @Override
    public double calculateDiscount(double orderAmount) {
        if (orderAmount >= 1000) {
            return orderAmount * 0.15;
        }
        return 0;
    }

    @Override
    public String getCustomerType() {
        return "GoldCustomer";
    }

    @Override
    public int calculateBonusPoints(double orderAmount) {
        return (int) (2 * (orderAmount / 100));
    }
}
