package lab4;

/** Трёхмерная точка; наследуется от двумерной, поэтому подходит под ограничение T extends Point2D. */
public class Point3D extends Point2D {
    private double z;

    public Point3D() { this(0, 0, 0); }

    public Point3D(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    public double getZ() { return z; }
    public void setZ(double z) { this.z = z; }

    @Override
    public String toString() {
        return String.format("(%.2f; %.2f; %.2f)", getX(), getY(), z);
    }
}
