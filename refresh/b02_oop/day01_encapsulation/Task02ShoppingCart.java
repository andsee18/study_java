package b02_oop.day01_encapsulation;

/**
 * Задача 2. Корзина интернет-магазина
 * <p>
 * Спроектируй корзину, которая умеет добавлять товары, считать общую стоимость
 * и применять скидку. На этом этапе используй обычный массив товаров или
 * фиксированный лимит элементов; коллекции пока не используй.
 * <p>
 * Создай класс Product:
 * - private String name;
 * - private double price;
 * - private int quantity;
 * - конструктор принимает все три значения;
 * - имя не может быть пустым;
 * - цена должна быть больше нуля;
 * - количество не может быть меньше нуля;
 * - для каждого поля сделай необходимые геттеры;
 * - сеттеры допускаются только там, где ты можешь сохранить проверки
 * (нельзя разрешать отрицательную цену или количество).
 * <p>
 * Создай класс ShoppingCart:
 * - товары должны храниться внутри корзины;
 * - вместимость корзины — 5 товаров;
 * - добавление товара выполняется методом addProduct(Product product);
 * - null и добавление при заполненной корзине должны отклоняться;
 * - метод должен возвращать boolean: успешность добавления;
 * - getTotalPrice() возвращает сумму price * quantity всех товаров;
 * - applyDiscount(double percent) применяет скидку от 0 до 100 процентов;
 * - недопустимый процент скидки не должен менять корзину;
 * - printReceipt() выводит товары, их количество, стоимость каждой позиции
 * и итоговую стоимость.
 * <p>
 * Не делай поля Product и ShoppingCart public. Внешний код должен работать
 * с объектами только через конструкторы, геттеры и методы.
 * <p>
 * Сценарий в Main:
 * 1. Создай товары "Keyboard" за 3000 рублей в количестве 1,
 * "Mouse" за 1500 рублей в количестве 2 и "USB cable" за 500 рублей
 * в количестве 3.
 * 2. Создай корзину и добавь в нее все товары.
 * 3. Выведи общую стоимость до скидки.
 * 4. Примени скидку 10 процентов.
 * 5. Выведи чек.
 * 6. Попробуй добавить null и применить скидку 150 процентов.
 * <p>
 * Ожидаемое поведение:
 * - добавление трех товаров успешно;
 * - сумма до скидки равна 7500 рублей;
 * - сумма после скидки равна 6750 рублей;
 * - null и скидка 150 процентов отклоняются без поломки корзины.
 */
public class Task02ShoppingCart {
    public static void main(String[] args) {
        Product product1 = new Product("Keyboard", 3000, 1);
        Product product2 = new Product("Mouse", 1500, 2);
        Product product3 = new Product("USB cable", 500, 3);
        ShoppingCart shoppingCart1 = new ShoppingCart();
        shoppingCart1.addProduct(product1);
        shoppingCart1.addProduct(product2);
        shoppingCart1.addProduct(product3);
        shoppingCart1.getTotalPrice();
        shoppingCart1.applyDiscount(10);
        shoppingCart1.printReceipt();
        shoppingCart1.addProduct(null);
        shoppingCart1.applyDiscount(150);

    }
}

class ShoppingCart {
    private Product[] backet = new Product[5];
    private boolean discount = false;
    private double discountPrice = 0;

    public void printReceipt() {
        for (Product i : backet) {
            if (i == null) {
                continue;
            }
            System.out.println("Товар: " + i.getName());
            System.out.println("Количество " + i.getQuantity());
            System.out.println("Стоимость: " + i.getPrice());
        }
        if (!discount) {
            getTotalPrice();
        } else {
            System.out.println("Общая сумма корзины: " + discountPrice);
        }
    }

    public void applyDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            System.out.println("Неверное значение!");
        } else {
            double totalPrice = 0;
            for (Product i : backet) {
                if (i == null) {
                    continue;
                }
                totalPrice += (i.getPrice() * i.getQuantity());
            }
            totalPrice = totalPrice - totalPrice * (percent / 100);
            System.out.println("Цена корзины после применения скидки: " + totalPrice);
            discount = true;
            discountPrice = totalPrice;
        }
    }

    public void getTotalPrice() {
        double totalPrice = 0;
        for (Product i : backet) {
            if (i == null) {
                continue;
            }
            totalPrice += (i.getPrice() * i.getQuantity());
        }
        System.out.println("Общая сумма корзины: " + totalPrice);
    }

    public boolean addProduct(Product product) {
        int count = 0;
        if (product == null) {
            System.out.println("Продукт не может быть пустым!");
            return false;
        }
        for (Product i : backet) {
            if (i == null) {
                count++;
            }
        }
        if (count == 0) {
            System.out.println("Корзина заполнена!");
            return false;
        }
        for (int i = 0; i < backet.length; i++) {
            if (backet[i] == null) {
                backet[i] = product;
                System.out.println("Продукт добавлен в корзину!");
                return true;
            }
        }
        return false;
    }
}

class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Пустое имя");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Неверная цена");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Неверное количество");
        }
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Неверная цена");
        }
        this.price = price;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Неверное количество");
        }
        this.quantity = quantity;
    }
}
