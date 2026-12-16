package b02_5_strings_exceptions_io.day04_control_block;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Repository<T extends Identifiable> {
    List<T> objects = new ArrayList<>();

    public Iterable<T> getAll() {
        return objects;
    }

    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Неверное значение");
        }
        objects.add(item);
    }

    public T findById(int id) {
        for (int i = 0; i < objects.size(); i++) {
            if (objects.get(i).getId() == id) {
                return objects.get(i);
            }
        }
        return null;
    }

    public boolean removeById(int id) {
        Iterator<T> iterator = objects.iterator();
        while (iterator.hasNext()) {
            T object = iterator.next();
            if (object.getId() == id) {
                iterator.remove();
                System.out.println("Удаление элемента завершено!");
                return true;
            }
        }
        System.out.println("Элемент не найден!");
        return false;
    }

}
