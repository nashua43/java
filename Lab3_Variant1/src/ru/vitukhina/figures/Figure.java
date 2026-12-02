package ru.vitukhina.figures;
public abstract class Figure {
    private final String name;
    protected Figure(String name) { this.name = name; }
    public String getName() { return name; }
    public abstract double area();
    @Override public String toString() { return name + ", площадь = " + String.format("%.2f", area()); }
}
