package b02_5_strings_exceptions_io.day03_generics;


/**
 * Задача 2. Универсальный поиск
 * <p>
 * Создай обобщенный статический метод printArray(T[] array), который выводит
 * элементы массива любого ссылочного типа через пробел.
 * <p>
 * Требования:
 * - метод должен иметь собственный параметр типа;
 * - не создавай отдельную версию метода для String и Integer;
 * - корректно обработай null-массив через IllegalArgumentException.
 * <p>
 * В Main вызови один и тот же метод для массивов String, Integer и Double.
 */
public class Task02GenericMethod {
    public static void main(String[] args) {
        String[] words = {"привет", "пока", "как дела"};
        Integer[] numbers = {121, 2, 22};

        Double[] doubleNumbers = {12.33, 123.77, 99.0};

        printArray(words);
        printArray(numbers);
        printArray(doubleNumbers);

    }

    public static <T> void printArray(T[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Массив пуст");
        }
        for (T element : array) {
            System.out.print(element + " ");
        }
    }

}
