package ru.vitukhina.birds;
import java.util.Random;
public class Parrot extends Bird {
    private final String phrase;
    private final Random random;
    public Parrot(String name, String phrase) {
        super(name);
        if (phrase == null || phrase.isEmpty()) throw new IllegalArgumentException("Текст попугая не может быть пустым.");
        this.phrase = phrase; this.random = new Random();
    }
    public String getPhrase() { return phrase; }
    @Override public void sing() {
        int count = random.nextInt(phrase.length()) + 1;
        System.out.println(phrase.substring(0, count));
    }
    @Override public String toString() { return "Попугай: " + getName() + ", текст: " + phrase; }
}
