package b02_5_strings_exceptions_io.day03_generics.task3;


public class Product implements Identifiable {
    private int id;

    public Product(int id) {
        this.id = id;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Product id: " + id;
    }
}
