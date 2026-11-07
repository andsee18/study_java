package b02_oop.day02_inheritance_polymorphism.task05_customer_discount;

public interface BonusProgram {
    int calculateBonusPoints(double orderAmount);

    default boolean isLargeOrder(double orderAmount) {
        return orderAmount >= 10000;
    }
}
