package ru.vitukhina.geometry;

import java.util.Arrays;

/** Ломаная линия, состоящая минимум из двух точек. */
public class PolygonalChain {
    private final Point[] points;
    public PolygonalChain(Point[] points) {
        if (points == null || points.length < 2)
            throw new IllegalArgumentException("Для ломаной нужны минимум две точки.");
        this.points = new Point[points.length];
        for (int i = 0; i < points.length; i++) {
            if (points[i] == null) throw new IllegalArgumentException("Точка ломаной не может быть null.");
            this.points[i] = new Point(points[i]);
        }
    }
    public PolygonalChain(PolygonalChain other) {
        this(other == null ? null : other.points);
    }
    public int getPointCount() { return points.length; }
    public Point getPoint(int index) { checkIndex(index); return new Point(points[index]); }
    public void setPoint(int index, Point point) {
        checkIndex(index);
        if (point == null) throw new IllegalArgumentException("Точка не может быть null.");
        points[index] = new Point(point);
    }
    public double getLength() {
        double length = 0;
        for (int i = 1; i < points.length; i++) length += points[i - 1].distanceTo(points[i]);
        return length;
    }
    private void checkIndex(int index) {
        if (index < 0 || index >= points.length) throw new IndexOutOfBoundsException("Индекс точки вне диапазона.");
    }
    @Override public String toString() { return "Ломаная: " + Arrays.toString(points); }
}
