package lab4;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/** Обобщённое накопление исходных элементов в коллекцию или другую структуру. */
public class GenericCollector {
    private final String name;

    public GenericCollector() { this("Сбор коллекции"); }
    public GenericCollector(String name) { this.name = name; }

    public <T, P> P collect(List<T> source, Supplier<P> collectionFactory, BiConsumer<P, T> addValue) {
        if (source == null || collectionFactory == null || addValue == null)
            throw new IllegalArgumentException("Аргументы метода collect не должны быть null.");
        P result = collectionFactory.get();
        for (T item : source) addValue.accept(result, item);
        return result;
    }

    @Override
    public String toString() { return "GenericCollector{" + name + "}"; }
}
