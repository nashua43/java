package ru.vitukhina.birds;
import java.util.Random;
public class Cuckoo extends Bird {
    private final Random random;
    public Cuckoo(String name) { super(name); this.random = new Random(); }
    @Override public void sing() {
        int count = random.nextInt(10) + 1;
        for (int i = 0; i < count; i++) System.out.println("ку-ку");
    }
    @Override public String toString() { return "Кукушка: " + getName(); }
}
