package ru.vitukhina.geometry;

/** Квадрат с заданным левым верхним углом и положительной длиной стороны. */
public class Square {
    private final Point topLeft;
    private double sideLength;
    public Square(Point topLeft, double sideLength) {
        if (topLeft == null) throw new IllegalArgumentException("Верхний левый угол обязателен.");
        this.topLeft = new Point(topLeft);
        setSideLength(sideLength);
    }
    public Square(double x, double y, double sideLength) { this(new Point(x, y), sideLength); }
    public Point getTopLeft() { return new Point(topLeft); }
    public double getSideLength() { return sideLength; }
    public void setSideLength(double sideLength) {
        if (!Double.isFinite(sideLength) || sideLength <= 0)
            throw new IllegalArgumentException("Длина стороны квадрата должна быть больше нуля.");
        this.sideLength = sideLength;
    }
    public PolygonalChain getPolygonalChain() {
        double x = topLeft.getX(), y = topLeft.getY();
        return new PolygonalChain(new Point[] {
            new Point(x, y), new Point(x + sideLength, y),
            new Point(x + sideLength, y + sideLength), new Point(x, y + sideLength)
        });
    }
    @Override public String toString() {
        return "Квадрат в точке " + topLeft + " со стороной " + sideLength;
    }
}
