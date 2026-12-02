package ru.vitukhina.points;

/** Точка с одной, двумя или тремя целочисленными координатами и необязательными цветом/временем. */
public class PointDescriptor {
    private final Integer x;
    private final Integer y;
    private final Integer z;
    private final String color;
    private final String appearanceTime;

    public PointDescriptor(Integer x, Integer y, Integer z, String color, String appearanceTime) {
        if (x == null) throw new IllegalArgumentException("Координата X обязательна.");
        if (z != null && y == null)
            throw new IllegalArgumentException("Для трёхмерной точки координата Y обязательна.");
        this.x = x; this.y = y; this.z = z;
        this.color = normalize(color);
        this.appearanceTime = normalize(appearanceTime);
    }
    public Integer getX() { return x; }
    public Integer getY() { return y; }
    public Integer getZ() { return z; }
    public String getColor() { return color; }
    public String getAppearanceTime() { return appearanceTime; }
    private String normalize(String value) { return value == null || value.isBlank() ? null : value.trim(); }
    @Override public String toString() {
        StringBuilder result = new StringBuilder("Точка [").append(x);
        if (y != null) result.append(", ").append(y);
        if (z != null) result.append(", ").append(z);
        result.append("]");
        if (color != null) result.append(", цвет: ").append(color);
        if (appearanceTime != null) result.append(", время: ").append(appearanceTime);
        return result.toString();
    }
}
