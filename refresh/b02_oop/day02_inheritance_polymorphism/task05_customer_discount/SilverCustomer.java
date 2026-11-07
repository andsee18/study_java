package b02_oop.day02_inheritance_polymorphism.task05_customer_discount;

public class SilverCustomer extends Customer implements BonusProgram {

    public SilverCustomer(String name) {
        super(name);
    }

    @Override
    public double calculateDiscount(double orderAmount) {
        if (orderAmount >= 1000) {
            return orderAmount * 0.07;
        }
        return 0;
    }

    @Override
    public String getCustomerType() {
        return "SilverCustomer";
    }

    @Override
    public int calculateBonusPoints(double orderAmount) {
        return (int) (orderAmount / 100);
    }
}
