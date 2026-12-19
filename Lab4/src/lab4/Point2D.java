package lab4;

/** Двумерная точка. */
public class Point2D {
    private double x;
    private double y;

    public Point2D() { this(0, 0); }

    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }
    public double getY() { return y; }
    public void setY(double y) { this.y = y; }

    @Override
    public String toString() {
        return String.format("(%.2f; %.2f)", x, y);
    }
}
