package ru.vitukhina.geometry;

/** Двумерная точка. */
public class Point {
    private double x;
    private double y;

    public Point(double x, double y) { this.x = x; this.y = y; }
    public Point(Point other) {
        if (other == null) throw new IllegalArgumentException("Точка не может быть null.");
        this.x = other.x; this.y = other.y;
    }
    public double getX() { return x; }
    public double getY() { return y; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
    public void setCoordinates(double x, double y) { this.x = x; this.y = y; }
    public double distanceTo(Point other) {
        if (other == null) throw new IllegalArgumentException("Точка не задана.");
        return Math.hypot(x - other.x, y - other.y);
    }
    @Override public String toString() { return String.format("(%.2f; %.2f)", x, y); }
}
