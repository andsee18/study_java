package b02_5_strings_exceptions_io.day03_generics.task3;

import java.util.ArrayList;
import java.util.List;

/**
 * Задача 3. Универсальное хранилище
 * <p>
 * Создай интерфейс Identifiable с методом int getId().
 * <p>
 * Создай обобщенный класс Repository<T extends Identifiable>, который хранит
 * массив или список объектов типа T.
 * <p>
 * Требования:
 * - add(T item) добавляет объект;
 * - findById(int id) возвращает объект с таким id или null;
 * - removeById(int id) удаляет объект и возвращает boolean;
 * - null добавлять нельзя;
 * - Repository не должен принимать тип, который не реализует Identifiable.
 * <p>
 * Создай два бизнес-класса, например Product и Customer, реализующих
 * Identifiable. Создай Repository<Product> и Repository<Customer>.
 * <p>
 * В Main положи объекты обоих типов в соответствующие хранилища, найди их
 * по id и проверь удаление. Обработку выполняй через общий тип Repository,
 * не дублируя класс для каждого бизнес-объекта.
 */
public class Task03GenericRepository {
    public static void main(String[] args) {
        Repository<Product> productRepository = new Repository<>();
        Repository<Customer> customerRepository = new Repository<>();
        Product product = new Product(1);
        Product product1 = new Product(2);
        Customer customer = new Customer(1);
        Customer customer1 = new Customer(2);
        productRepository.add(product);
        productRepository.add(product1);
        customerRepository.add(customer);
        customerRepository.add(customer1);

        System.out.println(productRepository.findById(2));
        System.out.println(customerRepository.findById(1));

        System.out.println(productRepository.removeById(2));
        System.out.println(customerRepository.removeById(1));

    }
}

class Repository<T extends Identifiable> {
    List<T> objects = new ArrayList<>();

    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Неверное значение");
        }
        objects.add(item);
    }

    public T findById(int id) {
        for (T element : objects) {
            if (element.getId() == id) {
                return element;
            }
        }
        return null;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < objects.size(); i++) {
            if (objects.get(i).getId() == id) {
                objects.remove(i);
                return true;
            }
        }
        return false;
    }
}
