package ru.vitukhina.collections;

import java.util.Arrays;

/** Неизменяемая обёртка над массивом int. */
public final class ImmutableIntList {
    private final int[] values;

    public ImmutableIntList(int[] values) {
        this.values = values == null ? new int[0] : values.clone();
    }
    public ImmutableIntList(int first, int... rest) {
        this.values = new int[rest.length + 1];
        this.values[0] = first;
        System.arraycopy(rest, 0, this.values, 1, rest.length);
    }
    public ImmutableIntList(ImmutableIntList other) {
        if (other == null) throw new IllegalArgumentException("Исходный список не может быть null.");
        this.values = other.values.clone();
    }
    public int get(int index) { checkIndex(index); return values[index]; }

    /** Возвращает новый список с заменённым элементом; исходный объект остаётся неизменным. */
    public ImmutableIntList with(int index, int newValue) {
        checkIndex(index);
        int[] copy = values.clone();
        copy[index] = newValue;
        return new ImmutableIntList(copy);
    }
    public boolean isEmpty() { return values.length == 0; }
    public int size() { return values.length; }
    public int[] toArray() { return values.clone(); }
    private void checkIndex(int index) {
        if (index < 0 || index >= values.length)
            throw new IndexOutOfBoundsException("Индекс должен быть от 0 до " + (values.length - 1) + ".");
    }
    @Override public String toString() { return Arrays.toString(values); }
}
