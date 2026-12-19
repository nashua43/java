package lab4;

/** Неизменяемое обобщённое хранилище. Может содержать null. */
public class Storage<T> {
    private final T value;

    public Storage(T value) { this.value = value; }

    public T getValue() { return value; }

    /** Возвращает сохранённое значение или альтернативу, если внутри null. */
    public T getOrElse(T alternative) {
        return value == null ? alternative : value;
    }

    @Override
    public String toString() {
        return "Storage{" + (value == null ? "null" : value) + "}";
    }
}
