package ru.vitukhina.main;
import ru.vitukhina.birds.Bird;
import ru.vitukhina.figures.Figure;
import ru.vitukhina.geometry.Line;

/** Методы общего назначения для демонстрации полиморфизма. */
public class Calculations {
    private String description;
    public Calculations() { this.description = "Общие вычисления"; }
    public String getDescription() { return description; }
    public double sum(double... values) {
        double result = 0;
        for (double value : values) result += value;
        return result;
    }
    public void birdMarket(Bird... birds) {
        for (Bird bird : birds) { System.out.println(bird); bird.sing(); }
    }
    public double totalArea(Figure... figures) {
        double result = 0;
        for (Figure figure : figures) { System.out.println(figure); result += figure.area(); }
        return result;
    }
    public double totalLength(Line... lines) {
        double result = 0;
        for (Line line : lines) result += line.getLength();
        return result;
    }
    @Override public String toString() { return description; }
}
