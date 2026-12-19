package lab4;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/** Главный класс: консольное меню и демонстрация всех задач варианта 1. */
public class Main {
    private final String applicationName;
    private final Scanner scanner;

    public Main(String applicationName) {
        this.applicationName = applicationName;
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        new Main("Лабораторная работа №4 — вариант 1").run();
    }

    public void run() {
        System.out.println("============================================");
        System.out.println(applicationName);
        System.out.println("Обобщённые типы, параметризация и методы");
        System.out.println("============================================");
        while (true) {
            printMenu();
            int choice = readInt("Выберите пункт: ", 0, 8);
            if (choice == 0) {
                System.out.println("Работа программы завершена.");
                break;
            }
            try {
                switch (choice) {
                    case 1 -> runStorageTask();
                    case 2 -> runGenericLineTask();
                    case 3 -> runShiftTask();
                    case 4 -> runFunctionTask();
                    case 5 -> runFilterTask();
                    case 6 -> runReduceTask();
                    case 7 -> runCollectorTask();
                    case 8 -> runAllTasks();
                    default -> System.out.println("Такого пункта нет.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Ошибка данных: " + ex.getMessage());
            }
            System.out.println("\nНажмите Enter, чтобы вернуться в меню...");
            scanner.nextLine();
        }
    }

    private void printMenu() {
        System.out.println("\n---------------- МЕНЮ ----------------");
        System.out.println("1. Задание 1.2 — хранилище без null");
        System.out.println("2. Задание 1.5 — обобщённая линия");
        System.out.println("3. Задание 2.1 — сдвиг линии по X");
        System.out.println("4. Задание 3.1 — обобщённая функция");
        System.out.println("5. Задание 3.2 — обобщённый фильтр");
        System.out.println("6. Задание 3.3 — сокращение списка");
        System.out.println("7. Задание 3.4 — коллекционирование");
        System.out.println("8. Выполнить все задания по порядку");
        System.out.println("0. Выход");
        System.out.println("--------------------------------------");
    }

    private void runAllTasks() {
        runStorageTask();
        runGenericLineTask();
        runShiftTask();
        runFunctionTask();
        runFilterTask();
        runReduceTask();
        runCollectorTask();
    }

    // Задание 1.2. Хранилище допускает null, но getOrElse возвращает альтернативу.
    private void runStorageTask() {
        section("Задание 1.2. Хранилище без null");
        System.out.println("Пустой ввод означает null.");

        Storage<Integer> numberStorageNull = new Storage<>(null);
        printStorage("Числовое хранилище с null, альтернатива 0", numberStorageNull, 0);

        int number99;
        do {
            number99 = readInt("Введите 99 для второго числового хранилища: ");
            if (number99 != 99) System.out.println("По условию этой задачи значение должно быть 99.");
        } while (number99 != 99);
        Storage<Integer> numberStorage = new Storage<>(number99);
        printStorage("Числовое хранилище со значением 99, альтернатива -1", numberStorage, -1);

        Storage<String> textStorageNull = new Storage<>(null);
        printStorage("Строковое хранилище с null, альтернатива default", textStorageNull, "default");

        String text;
        do {
            text = readLine("Введите hello для второго строкового хранилища: ");
            if (!text.equals("hello")) System.out.println("По условию этой задачи значение должно быть hello.");
        } while (!text.equals("hello"));
        Storage<String> textStorage = new Storage<>(text);
        printStorage("Строковое хранилище со значением hello, альтернатива hello world", textStorage, "hello world");
    }

    private <T> void printStorage(String caption, Storage<T> storage, T alternative) {
        System.out.println(caption + ": " + storage.getOrElse(alternative));
        System.out.println("Объект: " + storage);
    }

    // Задание 1.5. GenericLine ограничен Point2D; Point3D наследуется от Point2D.
    private void runGenericLineTask() {
        section("Задание 1.5. Обобщённая линия");
        System.out.println("Создаём линию с двумерными точками.");
        Point2D start2D = readPoint2D("начальной");
        Point2D end2D = readPoint2D("конечной");
        GenericLine<Point2D> line2D = new GenericLine<>("Двумерная линия", start2D, end2D);
        System.out.println(line2D);

        System.out.println("\nСоздаём линию с трёхмерными точками.");
        Point3D start3D = readPoint3D("начальной");
        Point3D end3D = readPoint3D("конечной");
        GenericLine<Point3D> line3D = new GenericLine<>("Трёхмерная линия", start3D, end3D);
        System.out.println(line3D);
        System.out.println("Тип точки линии задаётся параметром GenericLine<T>.");
    }

    // Задание 2.1. Метод принимает линию с любой разрешённой точкой.
    private void runShiftTask() {
        section("Задание 2.1. Сдвинуть линию");
        Point3D start = readPoint3D("начальной");
        Point3D end = readPoint3D("конечной");
        GenericLine<Point3D> line = new GenericLine<>("Линия до сдвига", start, end);
        System.out.println("До сдвига: " + line);
        LineShifter shifter = new LineShifter(10);
        shifter.shiftStartX(line);
        line.setTitle("Линия после сдвига");
        System.out.println("После сдвига начальной точки на 10 по X: " + line);
    }

    // Задание 3.1. Функция: String -> length, число -> abs, массив -> max.
    private void runFunctionTask() {
        section("Задание 3.1. Обобщённая функция apply");
        GenericFunction function = new GenericFunction();

        List<String> words = readStringList("Введите строки для вычисления длины");
        List<Integer> lengths = function.applyToAll(words, String::length);
        System.out.println("Длины строк: " + lengths);

        List<Integer> numbers = readIntegerList("Введите целые числа для получения модулей");
        List<Integer> absoluteValues = function.applyToAll(numbers, Math::abs);
        System.out.println("Модули чисел: " + absoluteValues);

        List<int[]> arrays = readArrayList("Введите целочисленные массивы для поиска максимумов");
        List<Integer> maxima = function.applyToAll(arrays, array -> Arrays.stream(array).max().orElseThrow());
        System.out.println("Максимумы массивов: " + maxima);
    }

    // Задание 3.2. Фильтр: строки >= 3 символов, неположительные числа, массивы без положительных.
    private void runFilterTask() {
        section("Задание 3.2. Обобщённый фильтр test");
        GenericFilter filter = new GenericFilter();

        List<String> words = readStringList("Введите строки (останутся строки длиной не менее 3)");
        System.out.println("Результат: " + filter.filter(words, word -> word.length() >= 3));

        List<Integer> numbers = readIntegerList("Введите целые числа (останутся неположительные)");
        System.out.println("Результат: " + filter.filter(numbers, number -> number <= 0));

        List<int[]> arrays = readArrayList("Введите массивы (останутся массивы без положительных элементов)");
        List<int[]> selected = filter.filter(arrays, array -> Arrays.stream(array).noneMatch(value -> value > 0));
        System.out.println("Подходящие массивы: " + formatArrays(selected));
    }

    // Задание 3.3. Для пустого списка reduce возвращает заданное identity.
    private void runReduceTask() {
        section("Задание 3.3. Сокращение reduce");
        GenericReduce reduce = new GenericReduce();

        List<String> words = readStringList("Введите строки для объединения в одну строку");
        String joined = reduce.reduce(words, "", String::concat);
        System.out.println("Объединённая строка: " + joined);

        List<Integer> numbers = readIntegerList("Введите числа для вычисления суммы");
        int sum = reduce.reduce(numbers, 0, Integer::sum);
        System.out.println("Сумма: " + sum);

        int listCount = readInt("Сколько вложенных списков целых чисел создать? ", 0, 100);
        List<List<Integer>> nested = new ArrayList<>();
        for (int i = 0; i < listCount; i++) nested.add(readIntegerList("Вложенный список №" + (i + 1)));
        List<Integer> sizes = new GenericFunction().applyToAll(nested, List::size);
        int totalElements = reduce.reduce(sizes, 0, Integer::sum);
        System.out.println("Количество элементов во всех вложенных списках: " + totalElements);

        List<Integer> emptyList = new ArrayList<>();
        System.out.println("Проверка пустого списка: результат reduce = " + reduce.reduce(emptyList, 0, Integer::sum));
    }

    // Задание 3.4. Коллекция задаётся фабрикой, добавление — переданным действием.
    private void runCollectorTask() {
        section("Задание 3.4. Коллекционирование");
        GenericCollector collector = new GenericCollector();

        List<Integer> numbers = readNonZeroIntegerList("Введите ненулевые целые числа для разделения на положительные и отрицательные");
        Map<String, List<Integer>> numberGroups = collector.collect(
                numbers,
                LinkedHashMap::new,
                (groups, value) -> groups.computeIfAbsent(value > 0 ? "Положительные" : "Отрицательные", key -> new ArrayList<>()).add(value)
        );
        numberGroups.putIfAbsent("Положительные", new ArrayList<>());
        numberGroups.putIfAbsent("Отрицательные", new ArrayList<>());
        System.out.println("Разделение чисел: " + numberGroups);

        List<String> words = readStringList("Введите строки для группировки по одинаковой длине");
        Map<Integer, List<String>> wordsByLength = collector.collect(
                words, TreeMap::new,
                (groups, word) -> groups.computeIfAbsent(word.length(), key -> new ArrayList<>()).add(word)
        );
        System.out.println("Группировка строк по длине: " + wordsByLength);

        List<String> duplicates = readStringList("Введите строки, из которых нужно убрать повторы");
        Set<String> unique = collector.collect(duplicates, LinkedHashSet::new, Set::add);
        System.out.println("Набор без повторяющихся значений: " + unique);
    }

    private Point2D readPoint2D(String label) {
        System.out.println("Введите координаты " + label + " точки (2D):");
        return new Point2D(readDouble("x = "), readDouble("y = "));
    }

    private Point3D readPoint3D(String label) {
        System.out.println("Введите координаты " + label + " точки (3D):");
        return new Point3D(readDouble("x = "), readDouble("y = "), readDouble("z = "));
    }

    private List<String> readStringList(String title) {
        System.out.println("\n" + title + ".");
        int count = readInt("Количество строк (можно 0): ", 0, 100);
        List<String> result = new ArrayList<>();
        for (int i = 0; i < count; i++) result.add(readLine("Строка №" + (i + 1) + ": "));
        return result;
    }

    private List<Integer> readIntegerList(String title) {
        System.out.println("\n" + title + ".");
        int count = readInt("Количество чисел (можно 0): ", 0, 100);
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < count; i++) result.add(readInt("Число №" + (i + 1) + ": "));
        return result;
    }

    private List<Integer> readNonZeroIntegerList(String title) {
        List<Integer> values = readIntegerList(title);
        while (values.contains(0)) {
            System.out.println("Для разделения на две группы введите числа, отличные от нуля.");
            values = readIntegerList(title);
        }
        return values;
    }

    private List<int[]> readArrayList(String title) {
        System.out.println("\n" + title + ".");
        int count = readInt("Количество массивов (можно 0): ", 0, 100);
        List<int[]> arrays = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            int size = readInt("Размер массива №" + (i + 1) + " (минимум 1): ", 1, 100);
            int[] array = new int[size];
            for (int j = 0; j < size; j++) array[j] = readInt("  Элемент " + (j + 1) + ": ");
            arrays.add(array);
        }
        return arrays;
    }

    private String formatArrays(List<int[]> arrays) {
        return arrays.stream().map(Arrays::toString).collect(Collectors.joining(", ", "[", "]"));
    }

    private int readInt(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try { return Integer.parseInt(value.trim()); }
            catch (NumberFormatException ex) { System.out.println("Ошибка: введите целое число."); }
        }
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) return value;
            System.out.println("Введите число от " + min + " до " + max + ".");
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            String value = readLine(prompt).replace(',', '.');
            try {
                double parsed = Double.parseDouble(value.trim());
                if (Double.isFinite(parsed)) return parsed;
            } catch (NumberFormatException ignored) { }
            System.out.println("Ошибка: введите конечное число (например, 2.5).");
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private void section(String title) {
        System.out.println("\n============================================");
        System.out.println(title);
        System.out.println("============================================");
    }

    @Override
    public String toString() { return "Main{" + applicationName + "}"; }
}
