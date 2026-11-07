package b02_oop.day02_inheritance_polymorphism.task05_customer_discount;

public abstract class Customer {
    private String name;

    public Customer(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Пустое имя");
        }
        this.name = name;
    }

    protected String getName() {
        return name;
    }

    public abstract double calculateDiscount(double orderAmount);

    public abstract String getCustomerType();

    public void printDiscount(double orderAmount) {
        System.out.println(name + " : " + getCustomerType() + " : " + calculateDiscount(orderAmount));
    }
}
