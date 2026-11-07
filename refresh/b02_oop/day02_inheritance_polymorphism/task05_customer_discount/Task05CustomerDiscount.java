package b02_oop.day02_inheritance_polymorphism.task05_customer_discount;

/**
 * Задача 5. Расчет скидок для клиентов
 * <p>
 * Онлайн-магазин применяет разные правила скидок для типов клиентов.
 * Расчет должен работать через общий тип, а не через проверки конкретных
 * классов в Main.
 * <p>
 * Создай абстрактный класс Customer:
 * - private String name;
 * - конструктор запрещает null и пустое имя;
 * - protected getter для имени;
 * - public abstract double calculateDiscount(double orderAmount);
 * - public abstract String getCustomerType();
 * - public void printDiscount(double orderAmount) — выводит имя,
 * тип клиента и рассчитанную скидку.
 * <p>
 * Создай классы-наследники:
 * - RegularCustomer — скидка 3% для заказа от 1000 рублей, иначе 0%;
 * - SilverCustomer — скидка 7% для заказа от 1000 рублей, иначе 0%;
 * - GoldCustomer — скидка 15% для заказа от 1000 рублей, иначе 0%.
 * <p>
 * Создай интерфейс BonusProgram:
 * - int calculateBonusPoints(double orderAmount);
 * - default boolean isLargeOrder(double orderAmount) — возвращает true
 * для заказа от 10000 рублей.
 * <p>
 * SilverCustomer и GoldCustomer должны реализовать BonusProgram:
 * - Silver получает 1 бонусное очко за каждые 100 рублей;
 * - Gold получает 2 бонусных очка за каждые 100 рублей;
 * - RegularCustomer интерфейс BonusProgram реализовывать не должен.
 * <p>
 * Сценарий в Main:
 * 1. Создай массив Customer из RegularCustomer, SilverCustomer и GoldCustomer.
 * 2. Перебери массив и для каждого клиента вызови printDiscount(12000).
 * 3. Отдельно создай ссылки BonusProgram на SilverCustomer и GoldCustomer
 * и выведи их бонусные очки для заказа 12000.
 * 4. Проверь default-метод isLargeOrder(12000).
 * <p>
 * Ожидаемое поведение:
 * - скидки составят 360, 840 и 1800 рублей соответственно;
 * - Silver начислит 120 очков;
 * - Gold начислит 240 очков;
 * - заказ на 12000 считается крупным.
 * <p>
 * Не используй instanceof в основном цикле скидок: различия должны работать
 * за счет полиморфизма и переопределения методов.
 */
public class Task05CustomerDiscount {
    public static void main(String[] args) {
        Customer[] customers = new Customer[]{
                new RegularCustomer("Mike"),
                new SilverCustomer("Liza"),
                new GoldCustomer("Bob")
        };
        for (int i = 0; i < customers.length; i++) {
            customers[i].printDiscount(12000);
        }

        BonusProgram bonusProgram1 = new SilverCustomer("Mike");
        BonusProgram bonusProgram2 = new GoldCustomer("Roma");

        System.out.println(bonusProgram1.calculateBonusPoints(12000));
        System.out.println(bonusProgram2.calculateBonusPoints(12000));

        System.out.println(bonusProgram2.isLargeOrder(12000));
    }
}

