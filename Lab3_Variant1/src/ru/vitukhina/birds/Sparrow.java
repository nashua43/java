package ru.vitukhina.birds;
public class Sparrow extends Bird {
    public Sparrow(String name) { super(name); }
    @Override public void sing() { System.out.println("чырык"); }
    @Override public String toString() { return "Воробей: " + getName(); }
}
