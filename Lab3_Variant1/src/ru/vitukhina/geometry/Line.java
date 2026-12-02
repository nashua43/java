package ru.vitukhina.geometry;

import java.util.Objects;

/** Линия хранит собственные копии точек и не разделяет изменяемые объекты Point. */
public class Line implements Cloneable {
    private Point start;
    private Point end;

    public Line(Point start, Point end) {
        if (start == null || end == null) throw new IllegalArgumentException("Начало и конец линии обязательны.");
        this.start = new Point(start);
        this.end = new Point(end);
    }
    public Line(double x1, double y1, double x2, double y2) {
        this(new Point(x1, y1), new Point(x2, y2));
    }
    public Point getStart() { return new Point(start); }
    public Point getEnd() { return new Point(end); }
    public void setStart(Point point) {
        if (point == null) throw new IllegalArgumentException("Начальная точка не может быть null.");
        start = new Point(point);
    }
    public void setEnd(Point point) {
        if (point == null) throw new IllegalArgumentException("Конечная точка не может быть null.");
        end = new Point(point);
    }
    public double getLength() { return start.distanceTo(end); }

    @Override public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof Line)) return false;
        Line other = (Line) object;
        return Double.compare(start.getX(), other.start.getX()) == 0
            && Double.compare(start.getY(), other.start.getY()) == 0
            && Double.compare(end.getX(), other.end.getX()) == 0
            && Double.compare(end.getY(), other.end.getY()) == 0;
    }
    @Override public int hashCode() {
        return Objects.hash(start.getX(), start.getY(), end.getX(), end.getY());
    }
    @Override public Line clone() { return new Line(start, end); }
    @Override public String toString() { return "Линия: " + start + " -> " + end; }
}
