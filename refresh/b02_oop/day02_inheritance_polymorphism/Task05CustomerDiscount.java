package b02_oop.day02_inheritance_polymorphism;

/**
 * Задача 5. Расчет скидок для клиентов
 *
 * Онлайн-магазин применяет разные правила скидок для типов клиентов.
 * Расчет должен работать через общий тип, а не через проверки конкретных
 * классов в Main.
 *
 * Создай абстрактный класс Customer:
 * - private String name;
 * - конструктор запрещает null и пустое имя;
 * - protected getter для имени;
 * - public abstract double calculateDiscount(double orderAmount);
 * - public abstract String getCustomerType();
 * - public void printDiscount(double orderAmount) — выводит имя,
 *   тип клиента и рассчитанную скидку.
 *
 * Создай классы-наследники:
 * - RegularCustomer — скидка 3% для заказа от 1000 рублей, иначе 0%;
 * - SilverCustomer — скидка 7% для заказа от 1000 рублей, иначе 0%;
 * - GoldCustomer — скидка 15% для заказа от 1000 рублей, иначе 0%.
 *
 * Создай интерфейс BonusProgram:
 * - int calculateBonusPoints(double orderAmount);
 * - default boolean isLargeOrder(double orderAmount) — возвращает true
 *   для заказа от 10000 рублей.
 *
 * SilverCustomer и GoldCustomer должны реализовать BonusProgram:
 * - Silver получает 1 бонусное очко за каждые 100 рублей;
 * - Gold получает 2 бонусных очка за каждые 100 рублей;
 * - RegularCustomer интерфейс BonusProgram реализовывать не должен.
 *
 * Сценарий в Main:
 * 1. Создай массив Customer из RegularCustomer, SilverCustomer и GoldCustomer.
 * 2. Перебери массив и для каждого клиента вызови printDiscount(12000).
 * 3. Отдельно создай ссылки BonusProgram на SilverCustomer и GoldCustomer
 *   и выведи их бонусные очки для заказа 12000.
 * 4. Проверь default-метод isLargeOrder(12000).
 *
 * Ожидаемое поведение:
 * - скидки составят 360, 840 и 1800 рублей соответственно;
 * - Silver начислит 120 очков;
 * - Gold начислит 240 очков;
 * - заказ на 12000 считается крупным.
 *
 * Не используй instanceof в основном цикле скидок: различия должны работать
 * за счет полиморфизма и переопределения методов.
 */
public class Task05CustomerDiscount {
}
