package b02_oop.day02_inheritance_polymorphism.task05_customer_discount;

public class RegularCustomer extends Customer {
    public RegularCustomer(String name) {
        super(name);
    }

    @Override
    public double calculateDiscount(double orderAmount) {
        if (orderAmount >= 1000) {
            return orderAmount * 0.03;
        }
        return 0;
    }

    @Override
    public String getCustomerType() {
        return "RegularCustomer";
    }
}
