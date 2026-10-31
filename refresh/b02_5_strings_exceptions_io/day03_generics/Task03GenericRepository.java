package b02_5_strings_exceptions_io.day03_generics;

/**
 * Задача 3. Универсальное хранилище
 *
 * Создай интерфейс Identifiable с методом int getId().
 *
 * Создай обобщенный класс Repository<T extends Identifiable>, который хранит
 * массив или список объектов типа T.
 *
 * Требования:
 * - add(T item) добавляет объект;
 * - findById(int id) возвращает объект с таким id или null;
 * - removeById(int id) удаляет объект и возвращает boolean;
 * - null добавлять нельзя;
 * - Repository не должен принимать тип, который не реализует Identifiable.
 *
 * Создай два бизнес-класса, например Product и Customer, реализующих
 * Identifiable. Создай Repository<Product> и Repository<Customer>.
 *
 * В Main положи объекты обоих типов в соответствующие хранилища, найди их
 * по id и проверь удаление. Обработку выполняй через общий тип Repository,
 * не дублируя класс для каждого бизнес-объекта.
 */
public class Task03GenericRepository {
}
