package b02_5_strings_exceptions_io.day03_generics;


/**
 * Задача 1. Универсальная упаковка
 * <p>
 * Создай обобщенный класс Box<T>, который хранит одно значение любого типа.
 * <p>
 * Требования:
 * - поле value должно быть private;
 * - конструктор принимает значение типа T;
 * - метод getValue() возвращает значение;
 * - метод setValue(T value) заменяет значение;
 * - метод printValue() выводит значение и его класс.
 * <p>
 * В Main создай Box<String>, Box<Integer> и Box<Double>.
 * Вызови для каждого объекта getValue(), setValue() и printValue().
 * <p>
 * Не используй Object вместо параметра типа T.
 */
public class Task01GenericBox {
    public static void main(String[] args) {
        Box<String> boxString = new Box<>("привет");
        Box<Integer> boxInteger = new Box<>(123);
        Box<Double> boxDouble = new Box<>(123.33);
        System.out.println(boxString.getValue());
        boxString.setValue("пока");
        boxString.printValue();
        System.out.println(boxInteger.getValue());
        boxInteger.setValue(1233);
        boxInteger.printValue();
        System.out.println(boxDouble.getValue());
        boxDouble.setValue(33.2);
        boxDouble.printValue();
    }
}

class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public void printValue() {
        System.out.println("Значение: " + value + " класс: " + value.getClass());
    }
}
