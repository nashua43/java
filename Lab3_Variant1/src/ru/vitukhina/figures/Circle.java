package ru.vitukhina.figures;
import ru.vitukhina.geometry.Point;
public class Circle extends Figure {
    private final Point center;
    private final double radius;
    public Circle(Point center, double radius) {
        super("Круг");
        if (center == null || !Double.isFinite(radius) || radius <= 0)
            throw new IllegalArgumentException("Центр обязателен, радиус должен быть положительным.");
        this.center = new Point(center); this.radius = radius;
    }
    public Point getCenter() { return new Point(center); }
    public double getRadius() { return radius; }
    @Override public double area() { return Math.PI * radius * radius; }
}
