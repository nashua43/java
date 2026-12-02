package ru.vitukhina.main;
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

/** Возведение целого числа в целую степень из строковых параметров. */
public class Power {
    private String description;
    public Power() { this.description = "Возведение в степень"; }
    public double calculate(String x, String y) { return pow(parseInt(x), parseInt(y)); }
    @Override public String toString() { return description; }
}
