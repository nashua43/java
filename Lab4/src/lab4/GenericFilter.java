package lab4;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/** Обобщённая фильтрация списка (аналог filter). */
public class GenericFilter {
    private final String name;

    public GenericFilter() { this("Фильтрация списка"); }
    public GenericFilter(String name) { this.name = name; }

    public <T> List<T> filter(List<T> source, Predicate<? super T> condition) {
        if (source == null || condition == null) throw new IllegalArgumentException("Список и условие не должны быть null.");
        List<T> result = new ArrayList<>();
        for (T item : source) if (condition.test(item)) result.add(item);
        return result;
    }

    @Override
    public String toString() { return "GenericFilter{" + name + "}"; }
}
