package b02_oop.day02_inheritance_polymorphism.task04_payment_processing;

/**
 * Задача 4. Обработка платежей
 * <p>
 * Интернет-магазин поддерживает несколько способов оплаты. Нужно построить
 * общую архитектуру, чтобы магазин мог обрабатывать разные платежи
 * полиморфно, не проверяя конкретный тип оплаты через if или switch.
 * <p>
 * Создай интерфейс PaymentMethod:
 * - boolean pay(double amount);
 * - String getName();
 * - default void printReceipt(double amount) — выводит название способа
 * оплаты и сумму операции;
 * - static boolean isValidAmount(double amount) — возвращает true только
 * для положительной суммы.
 * <p>
 * Создай абстрактный класс AbstractPaymentMethod, который реализует интерфейс
 * PaymentMethod:
 * - private String accountId — идентификатор карты, телефона или кошелька;
 * - конструктор запрещает пустой идентификатор;
 * - protected getter для accountId;
 * - добавь в класс общий protected-метод для проверки суммы;
 * - конкретные способы оплаты должны наследоваться от
 * AbstractPaymentMethod и переопределить pay() и getName().
 * <p>
 * Создай классы:
 * - CardPayment — оплата банковской картой; успешна только если сумма
 * не превышает 100000;
 * - SbpPayment — оплата через СБП; успешна только если сумма не превышает
 * 50000;
 * - CryptoPayment — оплата криптовалютой; успешна только для суммы больше
 * 1000.
 * <p>
 * Некорректная сумма не должна считаться успешной. Каждый класс должен
 * переопределить pay() без изменения сигнатуры базового метода.
 * <p>
 * Сценарий в Main:
 * 1. Создай массив PaymentMethod из CardPayment, SbpPayment и CryptoPayment.
 * 2. Для каждого элемента вызови pay(5000), выведи имя способа и результат.
 * 3. Вызови default-метод printReceipt(5000).
 * 4. Отдельно проверь граничные случаи: pay(-100), pay(100000) для карты
 * и pay(500) для криптовалюты.
 * <p>
 * Ожидаемое поведение:
 * - все три способа успешно обрабатывают сумму 5000;
 * - отрицательная сумма отклоняется;
 * - карта принимает ровно 100000;
 * - криптовалюта отклоняет 500.
 *
 */
public class Task04PaymentProcessing {
    public static void main(String[] args) {
        PaymentMethod[] paymentMethods = new PaymentMethod[]{
                new CardPayment("5739"),
                new SbpPayment("4858"),
                new CryptoPayment("0029")};
        for (int i = 0; i < paymentMethods.length; i++) {
            System.out.println(paymentMethods[i].pay(5000));
            System.out.print(paymentMethods[i].getName());
            paymentMethods[i].printReceipt(5000);
        }
        CardPayment cardPayment = new CardPayment("2233");
        CryptoPayment cryptoPayment = new CryptoPayment("1385");
        System.out.println(cardPayment.pay(-100));
        System.out.println(cardPayment.pay(100000));
        System.out.println(cryptoPayment.pay(500));
    }


}
