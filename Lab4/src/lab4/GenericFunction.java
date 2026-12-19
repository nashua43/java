package lab4;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/** Обобщённое преобразование каждого элемента списка (аналог map). */
public class GenericFunction {
    private final String name;

    public GenericFunction() { this("Преобразование списка"); }
    public GenericFunction(String name) { this.name = name; }

    public <T, P> List<P> applyToAll(List<T> source, Function<? super T, ? extends P> action) {
        if (source == null || action == null) throw new IllegalArgumentException("Список и функция не должны быть null.");
        List<P> result = new ArrayList<>();
        for (T item : source) result.add(action.apply(item));
        return result;
    }

    @Override
    public String toString() { return "GenericFunction{" + name + "}"; }
}
