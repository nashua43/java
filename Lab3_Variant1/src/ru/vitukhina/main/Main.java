package ru.vitukhina.main;

import java.util.Scanner;
import ru.vitukhina.geometry.*;
import ru.vitukhina.collections.ImmutableIntList;
import ru.vitukhina.points.PointDescriptor;
import ru.vitukhina.birds.*;
import ru.vitukhina.figures.*;

/** Единственная точка входа проекта. */
public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final Calculations CALCULATIONS = new Calculations();
    private static final Power POWER = new Power();

    public Main() { }
    @Override public String toString() { return "Демонстрация лабораторной работы №3"; }

    public static void main(String[] args) {
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА №3 — ВАРИАНТ 1");
        if (args.length >= 2) {
            try { System.out.println("Результат " + args[0] + "^" + args[1] + " = " + POWER.calculate(args[0], args[1])); }
            catch (RuntimeException e) { System.out.println("Ошибка аргументов командной строки: " + e.getMessage()); }
        }
        boolean running = true;
        while (running) {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1 — Задание 1: линии и квадрат");
            System.out.println("2 — Задание 2: неизменяемый массив");
            System.out.println("3 — Задания 3–4: точки");
            System.out.println("4 — Задание 5.1: сложение");
            System.out.println("5 — Задание 5.2: птичий рынок");
            System.out.println("6 — Задание 5.3: общая площадь");
            System.out.println("7 — Задание 6.3 и 8.5: сравнение и клонирование линий");
            System.out.println("8 — Задание 7.3: возведение в степень");
            System.out.println("0 — Выход");
            int choice = readInt("Выберите пункт: ");
            try {
                switch (choice) {
                    case 1: demoLinesAndSquare(); break;
                    case 2: demoImmutableList(); break;
                    case 3: demoPoints(); break;
                    case 4: demoAddition(); break;
                    case 5: demoBirds(); break;
                    case 6: demoAreas(); break;
                    case 7: demoLineEqualsClone(); break;
                    case 8: demoPower(); break;
                    case 0: running = false; break;
                    default: System.out.println("Такого пункта нет.");
                }
            } catch (RuntimeException e) { System.out.println("Не удалось выполнить операцию: " + e.getMessage()); }
        }
        System.out.println("Программа завершена.");
    }

    private static void demoLinesAndSquare() {
        System.out.println("\nЗАДАНИЕ 1.6 — ОТДЕЛЬНЫЕ ЛИНИИ");
        Line first = readLine("Первая линия");
        Line second = readLine("Вторая линия");
        System.out.println(first + ", длина = " + first.getLength());
        System.out.println(second + ", длина = " + second.getLength());
        System.out.println("Изменим начало первой линии.");
        first.setStart(readPoint());
        System.out.println("Новая линия: " + first);
        System.out.println("Координаты конца: " + first.getEnd());

        System.out.println("\nЗАДАНИЕ 1.12 — КВАДРАТ");
        System.out.println("Для примера из методички введите верхний левый угол (5; 3), сторона 23.");
        Square square = new Square(readDouble("X: "), readDouble("Y: "), readPositive("Сторона: "));
        PolygonalChain chain = square.getPolygonalChain();
        System.out.println(square);
        System.out.println(chain);
        System.out.printf("Длина ломаной до перемещения: %.2f%n", chain.getLength());
        System.out.println("Введите новые координаты последней точки (для примера 15; 25).");
        chain.setPoint(chain.getPointCount() - 1, readPoint());
        System.out.println(chain);
        System.out.printf("Длина ломаной после перемещения: %.2f%n", chain.getLength());
        try { square.setSideLength(0); }
        catch (IllegalArgumentException e) { System.out.println("Проверка ограничения стороны: " + e.getMessage()); }
    }

    private static void demoImmutableList() {
        System.out.println("\nЗАДАНИЕ 2.1 — НЕИЗМЕНЯЕМЫЙ МАССИВ");
        int count = readInt("Количество элементов (0 или больше): ");
        if (count < 0 || count > 10000) throw new IllegalArgumentException("Размер должен быть от 0 до 10000.");
        int[] values = new int[count];
        for (int i = 0; i < count; i++) values[i] = readInt("Элемент " + i + ": ");
        ImmutableIntList list = new ImmutableIntList(values);
        System.out.println("Список: " + list + "; размер = " + list.size() + "; пустой = " + list.isEmpty());
        if (!list.isEmpty()) {
            int index = readInt("Индекс для чтения: ");
            System.out.println("Значение = " + list.get(index));
            int replaceIndex = readInt("Индекс для замены: ");
            int newValue = readInt("Новое значение: ");
            ImmutableIntList changed = list.with(replaceIndex, newValue);
            System.out.println("Новый список: " + changed);
            System.out.println("Старый список не изменился: " + list);
        }
        System.out.println("Обычный массив-копия: " + java.util.Arrays.toString(list.toArray()));
        System.out.println("Копия через конструктор: " + new ImmutableIntList(list));
    }

    private static void demoPoints() {
        System.out.println("\nЗАДАНИЕ 3.5 — ТРЁХМЕРНАЯ ТОЧКА");
        Point3D point3D = new Point3D(readDouble("X: "), readDouble("Y: "), readDouble("Z: "));
        System.out.println(point3D);
        System.out.println("\nЗАДАНИЕ 4.5 — ТОЧКИ С РАЗНЫМИ ХАРАКТЕРИСТИКАМИ");
        int dimension = readInt("Размерность точки (1, 2 или 3): ");
        if (dimension < 1 || dimension > 3) throw new IllegalArgumentException("Размерность должна быть 1, 2 или 3.");
        Integer x = readInt("X: ");
        Integer y = dimension >= 2 ? readInt("Y: ") : null;
        Integer z = dimension == 3 ? readInt("Z: ") : null;
        String color = readOptionalText("Цвет (Enter — пропустить): ");
        String time = readOptionalText("Время появления (Enter — пропустить): ");
        System.out.println(new PointDescriptor(x, y, z, color, time));
        System.out.println("Пример сохранённых типов 2D и 3D: " + new Point(4, 2) + " и " + new Point3D(4, 2, 5));
    }

    private static void demoAddition() {
        System.out.println("\nЗАДАНИЕ 5.1 — СЛОЖЕНИЕ");
        System.out.println("Введите набор чисел. Дробные значения можно вводить через точку или запятую.");
        int count = readInt("Количество чисел: ");
        if (count < 1 || count > 10000) throw new IllegalArgumentException("Количество должно быть от 1 до 10000.");
        double[] values = new double[count];
        for (int i = 0; i < count; i++) values[i] = readDouble("Число " + (i + 1) + ": ");
        System.out.println("Сумма = " + CALCULATIONS.sum(values));
    }

    private static void demoBirds() {
        System.out.println("\nЗАДАНИЕ 5.2 — ПТИЧИЙ РЫНОК");
        String parrotText = readRequiredText("Введите текст попугая: ");
        Bird[] birds = {
            new Sparrow("Воробей 1"), new Sparrow("Воробей 2"), new Sparrow("Воробей 3"),
            new Cuckoo("Кукушка 1"), new Cuckoo("Кукушка 2"),
            new Parrot("Попугай 1", parrotText), new Parrot("Попугай 2", parrotText)
        };
        CALCULATIONS.birdMarket(birds);
    }

    private static void demoAreas() {
        System.out.println("\nЗАДАНИЕ 5.3 — ОБЩАЯ ПЛОЩАДЬ НЕСКОЛЬКИХ ФИГУР");
        int circles = readInt("Количество кругов: ");
        int squares = readInt("Количество квадратов: ");
        if (circles < 0 || squares < 0 || circles + squares == 0 || circles + squares > 1000)
            throw new IllegalArgumentException("Нужно от 1 до 1000 фигур.");
        Figure[] figures = new Figure[circles + squares];
        int index = 0;
        for (int i = 0; i < circles; i++) {
            System.out.println("Круг " + (i + 1));
            Point center = readPoint();
            figures[index++] = new Circle(center, readPositive("Радиус: "));
        }
        for (int i = 0; i < squares; i++) {
            System.out.println("Квадрат " + (i + 1));
            Point corner = readPoint();
            figures[index++] = new SquareFigure(new Square(corner, readPositive("Сторона: ")));
        }
        System.out.printf("Суммарная площадь: %.2f%n", CALCULATIONS.totalArea(figures));
    }

    private static void demoLineEqualsClone() {
        System.out.println("\nЗАДАНИЕ 6.3 — СРАВНЕНИЕ ЛИНИЙ");
        Line first = readLine("Первая линия");
        Line second = readLine("Вторая линия");
        System.out.println("Линии равны: " + first.equals(second));
        System.out.println("\nЗАДАНИЕ 8.5 — КЛОНИРОВАНИЕ ЛИНИИ");
        Line copy = first.clone();
        System.out.println("Оригинал: " + first);
        System.out.println("Клон: " + copy);
        System.out.println("Объекты — разные: " + (first != copy));
        System.out.println("Суммарная длина: " + CALCULATIONS.totalLength(first, second, copy));
    }

    private static void demoPower() {
        System.out.println("\nЗАДАНИЕ 7.3 — ВОЗВЕДЕНИЕ В СТЕПЕНЬ");
        String x = readRequiredText("Введите целое X: ");
        String y = readRequiredText("Введите целое Y: ");
        System.out.println("Результат: " + POWER.calculate(x, y));
    }

    private static Line readLine(String title) {
        System.out.println(title + " — начальная точка:");
        Point start = readPoint();
        System.out.println(title + " — конечная точка:");
        Point end = readPoint();
        return new Line(start, end);
    }
    private static Point readPoint() { return new Point(readDouble("X: "), readDouble("Y: ")); }
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(INPUT.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Ошибка: введите целое число."); }
        }
    }
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(INPUT.nextLine().trim().replace(',', '.'));
                if (!Double.isFinite(value)) throw new NumberFormatException();
                return value;
            } catch (NumberFormatException e) { System.out.println("Ошибка: введите корректное число."); }
        }
    }
    private static double readPositive(String prompt) {
        while (true) { double value = readDouble(prompt); if (value > 0) return value; System.out.println("Значение должно быть больше нуля."); }
    }
    private static String readRequiredText(String prompt) {
        while (true) { System.out.print(prompt); String value = INPUT.nextLine().trim(); if (!value.isEmpty()) return value; System.out.println("Строка не должна быть пустой."); }
    }
    private static String readOptionalText(String prompt) {
        System.out.print(prompt); String value = INPUT.nextLine().trim(); return value.isEmpty() ? null : value;
    }
}
