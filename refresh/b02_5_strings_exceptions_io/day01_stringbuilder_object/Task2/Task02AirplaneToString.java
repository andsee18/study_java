package b02_5_strings_exceptions_io.day01_stringbuilder_object.Task2;

/**
 * Задача 2. Информация о самолете
 * <p>
 * Создай класс Airplane с полями:
 * - модель;
 * - год выпуска;
 * - количество пассажиров;
 * - дальность полета.
 * <p>
 * Все поля сделай private. Добавь конструктор и метод info(), который выводит
 * сведения о самолете.
 * <p>
 * Переопредели toString() так, чтобы вызов System.out.println(airplane)
 * выводил ту же информацию, что и info().
 * <p>
 * В Main создай:
 * Airplane airplane = new Airplane("Boeing", 2000, 150, 10000);
 * <p>
 * Проверь отдельно вызов info() и печать объекта через println.
 */
public class Task02AirplaneToString {
    public static void main(String[] args) {
        Airplane airplane = new Airplane("Airbus A320", 2015, 125, 12000);
        airplane.info();
        System.out.println(airplane);
    }
}
