package lab4;

import java.util.List;
import java.util.function.BinaryOperator;

/** Обобщённое сведение списка к одному значению (аналог reduce). */
public class GenericReduce {
    private final String name;

    public GenericReduce() { this("Сведение списка"); }
    public GenericReduce(String name) { this.name = name; }

    /** identity используется и для пустого списка, поэтому результат не будет null. */
    public <T> T reduce(List<T> source, T identity, BinaryOperator<T> operation) {
        if (source == null || operation == null || identity == null)
            throw new IllegalArgumentException("Список, начальное значение и операция должны быть заданы.");
        T result = identity;
        for (T item : source) result = operation.apply(result, item);
        return result;
    }

    @Override
    public String toString() { return "GenericReduce{" + name + "}"; }
}
