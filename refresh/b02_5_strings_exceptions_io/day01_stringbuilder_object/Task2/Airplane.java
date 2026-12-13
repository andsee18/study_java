package b02_5_strings_exceptions_io.day01_stringbuilder_object.Task2;

public class Airplane {
    private String model;
    private int year;
    private int count;
    private int range;

    public Airplane(String model, int year, int count, int range) {
        this.model = model;
        this.year = year;
        this.count = count;
        this.range = range;
    }

    public void info() {
        System.out.println(model + " : " + year + " : " + count + " : " + range);
    }

    @Override
    public String toString() {
        return model + " : " + year + " : " + count + " : " + range;
    }
}
