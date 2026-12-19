package lab4;

/** Операция сдвига начальной точки линии. */
public class LineShifter {
    private final double shiftX;

    public LineShifter() { this(10.0); }
    public LineShifter(double shiftX) { this.shiftX = shiftX; }

    /** Подходит для любой допустимой параметризации GenericLine. */
    public <T extends Point2D> void shiftStartX(GenericLine<T> line) {
        if (line == null) throw new IllegalArgumentException("Линия не может быть null.");
        T start = line.getStart();
        // Повторяем оба примера из условия: 5 -> 15, -7 -> -17.
        // Поэтому точка смещается на 10 единиц от нуля в сторону знака координаты.
        double direction = start.getX() < 0 ? -1.0 : 1.0;
        start.setX(start.getX() + direction * shiftX);
    }

    @Override
    public String toString() { return "LineShifter{shiftX=" + shiftX + "}"; }
}
