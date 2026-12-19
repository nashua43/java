package lab4;

/** Обобщённая линия. Тип точки задаётся при создании объекта. */
public class GenericLine<T extends Point2D> {
    private T start;
    private T end;
    private String title;

    public GenericLine(T start, T end) { this("Линия", start, end); }

    public GenericLine(String title, T start, T end) {
        if (start == null || end == null) throw new IllegalArgumentException("Точки линии не могут быть null.");
        this.title = title;
        this.start = start;
        this.end = end;
    }

    public T getStart() { return start; }
    public void setStart(T start) {
        if (start == null) throw new IllegalArgumentException("Начальная точка не может быть null.");
        this.start = start;
    }
    public T getEnd() { return end; }
    public void setEnd(T end) {
        if (end == null) throw new IllegalArgumentException("Конечная точка не может быть null.");
        this.end = end;
    }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    @Override
    public String toString() {
        return title + ": начало " + start + ", конец " + end;
    }
}
