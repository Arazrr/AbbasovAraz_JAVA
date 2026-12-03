package semester1.Practice_13_Abbasov_Araz;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public class Practice13_Main {

    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10();
        task11();
        task12();
        task13();
        task14();
        task15();
        task16();
        task17();
        task18();
        task19();
        task20();
        task21();
        task22();
        task23();
        task24();
        task25();
        task26();
        task27();
        task28();
        task29();
        task30();
    }

    private static void task(String title) {
        System.out.println();
        System.out.println("==============================================================");
        System.out.println(title);
        System.out.println("--------------------------------------------------------------");
    }

    private static String f(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    private static void printDoubleMap(HashMap<String, Double> map) {
        for (Map.Entry<String, Double> entry : map.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + f(entry.getValue()));
        }
    }

    private static void task1() {
        task("Завдання 1: Перший HashMap — Телефонна книга");

        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Олег", "+380501112233");
        phoneBook.put("Анна", "+380672223344");
        phoneBook.put("Максим", "+380933334455");
        phoneBook.put("Ірина", "+380634445566");

        System.out.println("Номер Анни: " + phoneBook.get("Анна"));
        String taras = phoneBook.get("Тарас");
        System.out.println("Номер Тараса: " + taras);
        System.out.println("Тарас == null: " + (taras == null));

        phoneBook.put("Олег", "+380509998877");
        System.out.println("Новий номер Олега: " + phoneBook.get("Олег"));

        String removed = phoneBook.remove("Максим");
        System.out.println("Видалено номер Максима: " + removed);

        System.out.println("Розмір мапи: " + phoneBook.size());
        System.out.println("Вміст: " + phoneBook);
    }

    public static double convertToUah(HashMap<String, Double> rates, String currency, double amount) {
        if (!rates.containsKey(currency)) {
            System.out.println("Попередження: валюти " + currency + " немає в курсах");
            return 0.0;
        }
        return amount * rates.get(currency);
    }

    private static void task2() {
        task("Завдання 2: Безпечне читання з getOrDefault() та перевірки containsKey / containsValue");

        HashMap<String, Double> currencyRates = new HashMap<>();
        currencyRates.put("USD", 41.2);
        currencyRates.put("EUR", 44.8);
        currencyRates.put("GBP", 52.1);

        System.out.println("100 USD = " + f(convertToUah(currencyRates, "USD", 100)) + " грн");
        System.out.println("50 EUR = " + f(convertToUah(currencyRates, "EUR", 50)) + " грн");
        System.out.println("20 PLN = " + f(convertToUah(currencyRates, "PLN", 20)) + " грн");

        System.out.println("getOrDefault(\"PLN\", 0.0) = " + currencyRates.getOrDefault("PLN", 0.0));
        System.out.println("containsValue(44.8) = " + currencyRates.containsValue(44.8));
    }

    private static void task3() {
        task("Завдання 3: put() проти putIfAbsent() і replace()");

        HashMap<String, String> settings = new HashMap<>();
        settings.put("theme", "dark");
        settings.put("lang", "uk");

        System.out.println("putIfAbsent(\"theme\", \"light\") -> " + settings.putIfAbsent("theme", "light"));
        System.out.println("putIfAbsent(\"fontSize\", \"14\") -> " + settings.putIfAbsent("fontSize", "14"));
        System.out.println("Стан мапи: " + settings);

        System.out.println("replace(\"lang\", \"en\") -> " + settings.replace("lang", "en"));
        System.out.println("replace(\"missingKey\", \"123\") -> " + settings.replace("missingKey", "123"));
        System.out.println("Стан мапи: " + settings);
        System.out.println("containsKey(\"missingKey\") = " + settings.containsKey("missingKey"));
    }

    public static String translate(HashMap<String, String> dict, String word) {
        if (word == null) {
            return "Невідомо";
        }
        String normalized = word.trim().toLowerCase();
        return dict.getOrDefault(normalized, "Переклад не знайдено");
    }

    private static void task4() {
        task("Завдання 4: Міні-перекладач слів (регістронезалежний пошук)");

        HashMap<String, String> dict = new HashMap<>();
        dict.put("apple", "яблуко");
        dict.put("book", "книга");
        dict.put("house", "будинок");
        dict.put("water", "вода");
        dict.put("friend", "друг");
        dict.put("city", "місто");

        System.out.println("\"Apple\" -> " + translate(dict, "Apple"));
        System.out.println("\"  BOOK  \" -> " + translate(dict, "  BOOK  "));
        System.out.println("\"unknown\" -> " + translate(dict, "unknown"));
        System.out.println("null -> " + translate(dict, null));
    }

    public static String login(HashMap<String, String> db, String user, String pass) {
        if (!db.containsKey(user)) {
            return "Користувача не знайдено";
        }
        if (db.get(user).equals(pass)) {
            return "Вхід успішний";
        }
        return "Невірний пароль";
    }

    private static void task5() {
        task("Завдання 5: Перевірка логіна та пароля (проста авторизація)");

        HashMap<String, String> credentials = new HashMap<>();
        credentials.put("alex_dev", "qwerty123");
        credentials.put("maria", "pass2024");
        credentials.put("admin", "root");
        credentials.put("oleg", "oleg777");

        System.out.println("alex_dev / qwerty123 -> " + login(credentials, "alex_dev", "qwerty123"));
        System.out.println("maria / wrong -> " + login(credentials, "maria", "wrong"));
        System.out.println("taras / 1111 -> " + login(credentials, "taras", "1111"));
    }

    public static void addPoints(HashMap<String, Integer> map, String client, int points) {
        if (points > 0) {
            map.put(client, map.getOrDefault(client, 0) + points);
        }
    }

    public static boolean spendPoints(HashMap<String, Integer> map, String client, int cost) {
        int current = map.getOrDefault(client, 0);
        if (cost > 0 && current >= cost) {
            map.put(client, current - cost);
            return true;
        }
        return false;
    }

    private static void task6() {
        task("Завдання 6: Оновлення балансу клієнтів у кав'ярні (бонусні бали)");

        HashMap<String, Integer> bonuses = new HashMap<>();

        addPoints(bonuses, "Софія", 50);
        System.out.println("Після першого нарахування: " + bonuses);

        addPoints(bonuses, "Софія", 30);
        System.out.println("Після повторного нарахування: " + bonuses);

        System.out.println("Списання 20 балів: " + spendPoints(bonuses, "Софія", 20));
        System.out.println("Баланс: " + bonuses);

        System.out.println("Списання 100 балів: " + spendPoints(bonuses, "Софія", 100));
        System.out.println("Баланс: " + bonuses);
    }

    private static void task7() {
        task("Завдання 7: Три способи обходу HashMap");

        HashMap<String, Integer> grades = new HashMap<>();
        grades.put("Java", 95);
        grades.put("Математика", 88);
        grades.put("Фізика", 76);
        grades.put("Бази даних", 91);
        grades.put("Англійська", 84);

        System.out.println("Предмети (keySet):");
        for (String subject : grades.keySet()) {
            System.out.println("  " + subject);
        }

        int sum = 0;
        for (Integer grade : grades.values()) {
            sum += grade;
        }
        System.out.println("Сума балів (values): " + sum);
        System.out.println("Середній бал: " + f((double) sum / grades.size()));

        System.out.println("Таблиця (entrySet):");
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
    }

    private static void task8() {
        task("Завдання 8: Пошук найдорожчого та найдешевшого товару в HashMap");

        HashMap<String, Double> menu = new HashMap<>();
        menu.put("Борщ", 120.0);
        menu.put("Вареники", 95.5);
        menu.put("Стейк", 350.0);
        menu.put("Салат Цезар", 140.0);
        menu.put("Омлет", 70.0);
        menu.put("Тірамісу", 110.0);

        String maxName = null;
        String minName = null;
        double maxPrice = 0;
        double minPrice = 0;
        double sum = 0;

        for (Map.Entry<String, Double> entry : menu.entrySet()) {
            double price = entry.getValue();
            if (maxName == null || price > maxPrice) {
                maxName = entry.getKey();
                maxPrice = price;
            }
            if (minName == null || price < minPrice) {
                minName = entry.getKey();
                minPrice = price;
            }
            sum += price;
        }

        System.out.println("Найдорожча страва: " + maxName + " — " + f(maxPrice) + " грн");
        System.out.println("Найдешевша страва: " + minName + " — " + f(minPrice) + " грн");
        System.out.println("Середня ціна: " + f(sum / menu.size()) + " грн");
    }

    public static void applyPercentChange(HashMap<String, Double> prices, double percent) {
        for (Map.Entry<String, Double> entry : prices.entrySet()) {
            double oldPrice = entry.getValue();
            entry.setValue(oldPrice * (1 + percent / 100.0));
        }
    }

    private static void task9() {
        task("Завдання 9: Масове оновлення цін (підвищення на відсоток)");

        HashMap<String, Double> prices = new HashMap<>();
        prices.put("Хліб", 30.0);
        prices.put("Молоко", 45.0);
        prices.put("Сир", 220.0);
        prices.put("Яйця", 80.0);
        prices.put("Масло", 135.0);

        System.out.println("Початкові ціни:");
        printDoubleMap(prices);

        applyPercentChange(prices, 10);
        System.out.println("Після +10%:");
        printDoubleMap(prices);

        applyPercentChange(prices, -5);
        System.out.println("Після -5%:");
        printDoubleMap(prices);
    }

    private static void task10() {
        task("Завдання 10: Демонстрація ConcurrentModificationException та правильне видалення через Iterator");

        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("Ноутбук", 5);
        stock.put("Мишка", 0);
        stock.put("Клавіатура", 12);
        stock.put("Монітор", 0);
        stock.put("Кабель", 30);
        stock.put("Навушники", 7);

        HashMap<String, Integer> forBadDemo = new HashMap<>(stock);
        try {
            for (String k : forBadDemo.keySet()) {
                if (forBadDemo.get(k) <= 0) {
                    forBadDemo.remove(k);
                }
            }
            System.out.println("Виняток не виник");
        } catch (ConcurrentModificationException e) {
            System.out.println("Спіймано ConcurrentModificationException при remove() усередині for-each");
        }

        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() <= 0) {
                it.remove();
            }
        }
        System.out.println("Склад після очищення через Iterator: " + stock);
    }

    public static HashMap<String, Integer> filterPassed(HashMap<String, Integer> all, int minScore) {
        HashMap<String, Integer> passed = new HashMap<>();
        for (Map.Entry<String, Integer> entry : all.entrySet()) {
            if (entry.getValue() >= minScore) {
                passed.put(entry.getKey(), entry.getValue());
            }
        }
        return passed;
    }

    private static void task11() {
        task("Завдання 11: Фільтрація студентів за прохідним балом (повернення нової мапи)");

        HashMap<String, Integer> results = new HashMap<>();
        results.put("Коваленко", 85);
        results.put("Шевченко", 54);
        results.put("Бондаренко", 72);
        results.put("Ткаченко", 41);
        results.put("Мельник", 90);
        results.put("Кравченко", 60);
        results.put("Олійник", 58);

        HashMap<String, Integer> passed = filterPassed(results, 60);

        System.out.println("Розмір вихідної мапи: " + results.size());
        System.out.println("Склали іспит (" + passed.size() + "):");
        for (Map.Entry<String, Integer> entry : passed.entrySet()) {
            System.out.println("  " + entry.getKey() + " — " + entry.getValue());
        }
    }

    public static ArrayList<String> findCitiesByCountry(HashMap<String, String> map, String targetCountry) {
        ArrayList<String> cities = new ArrayList<>();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue().equals(targetCountry)) {
                cities.add(entry.getKey());
            }
        }
        return cities;
    }

    private static void task12() {
        task("Завдання 12: Пошук усіх ключів за заданим значенням");

        HashMap<String, String> countryByCity = new HashMap<>();
        countryByCity.put("Київ", "Україна");
        countryByCity.put("Львів", "Україна");
        countryByCity.put("Варшава", "Польща");
        countryByCity.put("Краків", "Польща");
        countryByCity.put("Берлін", "Німеччина");

        System.out.println("Україна: " + findCitiesByCountry(countryByCity, "Україна"));
        System.out.println("Польща: " + findCitiesByCountry(countryByCity, "Польща"));
    }

    private static void task13() {
        task("Завдання 13: Підрахунок частоти слів у реченні (Word Frequency)");

        String text = "Java це мова і Java це інструмент і Java це круто";
        String[] words = text.toLowerCase().split(" ");

        HashMap<String, Integer> frequency = new HashMap<>();
        for (String word : words) {
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }

        String topWord = null;
        int topCount = 0;
        System.out.println("Таблиця частот:");
        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
            if (topWord == null || entry.getValue() > topCount) {
                topWord = entry.getKey();
                topCount = entry.getValue();
            }
        }
        System.out.println("Найчастіше слово: \"" + topWord + "\" (" + topCount + " разів)");
    }

    public static HashMap<Character, Integer> countChars(String text) {
        HashMap<Character, Integer> counts = new HashMap<>();
        for (char c : text.toLowerCase().toCharArray()) {
            if (c == ' ') {
                continue;
            }
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        return counts;
    }

    public static boolean areAnagrams(String a, String b) {
        return countChars(a).equals(countChars(b));
    }

    private static void task14() {
        task("Завдання 14: Підрахунок частоти літер у слові та перевірка анаграм");

        System.out.println("countChars(\"Java\") = " + countChars("Java"));
        System.out.println("(\"listen\", \"silent\") -> " + areAnagrams("listen", "silent"));
        System.out.println("(\"Java\", \"avaj\") -> " + areAnagrams("Java", "avaj"));
        System.out.println("(\"hello\", \"world\") -> " + areAnagrams("hello", "world"));
    }

    private static void task15() {
        task("Завдання 15: Система голосування за старосту групи");

        ArrayList<String> ballots = new ArrayList<>();
        ballots.add("Іваненко");
        ballots.add("Петренко");
        ballots.add("Іваненко");
        ballots.add("Сидоренко");
        ballots.add("Іваненко");
        ballots.add("Петренко");
        ballots.add("Іваненко");
        ballots.add("Сидоренко");
        ballots.add("Петренко");
        ballots.add("Іваненко");
        ballots.add("Сидоренко");
        ballots.add("Петренко");

        HashMap<String, Integer> tally = new HashMap<>();
        for (String ballot : ballots) {
            tally.put(ballot, tally.getOrDefault(ballot, 0) + 1);
        }

        String winner = null;
        int winnerVotes = 0;
        for (Map.Entry<String, Integer> entry : tally.entrySet()) {
            double percent = entry.getValue() * 100.0 / ballots.size();
            System.out.println("  " + entry.getKey() + ": " + entry.getValue() + " голосів (" + f(percent) + "%)");
            if (winner == null || entry.getValue() > winnerVotes) {
                winner = entry.getKey();
                winnerVotes = entry.getValue();
            }
        }
        System.out.println("Переможець: " + winner + " (" + winnerVotes + " голосів)");
    }

    private static void task16() {
        task("Завдання 16: Підсумування продажів за категоріями товарів");

        String[] categories = {"Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"};
        double[] amounts = {250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0};

        HashMap<String, Double> totalByCategory = new HashMap<>();
        for (int i = 0; i < categories.length; i++) {
            totalByCategory.put(categories[i], totalByCategory.getOrDefault(categories[i], 0.0) + amounts[i]);
        }

        printDoubleMap(totalByCategory);

        String topCategory = null;
        double topSum = 0;
        for (Map.Entry<String, Double> entry : totalByCategory.entrySet()) {
            if (topCategory == null || entry.getValue() > topSum) {
                topCategory = entry.getKey();
                topSum = entry.getValue();
            }
        }
        System.out.println("Найбільші витрати: " + topCategory + " — " + f(topSum) + " грн");
    }

    public static HashMap<String, Integer> mergeStocks(HashMap<String, Integer> a, HashMap<String, Integer> b) {
        HashMap<String, Integer> merged = new HashMap<>(a);
        for (Map.Entry<String, Integer> entry : b.entrySet()) {
            merged.put(entry.getKey(), merged.getOrDefault(entry.getKey(), 0) + entry.getValue());
        }
        return merged;
    }

    private static void task17() {
        task("Завдання 17: Об'єднання двох складів (mergeMaps)");

        HashMap<String, Integer> warehouseA = new HashMap<>();
        warehouseA.put("Ноутбук", 5);
        warehouseA.put("Мишка", 20);
        warehouseA.put("Монітор", 8);

        HashMap<String, Integer> warehouseB = new HashMap<>();
        warehouseB.put("Мишка", 15);
        warehouseB.put("Монітор", 4);
        warehouseB.put("Клавіатура", 10);

        HashMap<String, Integer> merged = mergeStocks(warehouseA, warehouseB);

        System.out.println("Склад A: " + warehouseA);
        System.out.println("Склад B: " + warehouseB);
        System.out.println("Об'єднаний склад: " + merged);
    }

    public static boolean canFulfillOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order) {
        for (Map.Entry<String, Integer> entry : order.entrySet()) {
            String item = entry.getKey();
            int needed = entry.getValue();
            if (warehouse.getOrDefault(item, 0) < needed) {
                return false;
            }
        }
        return true;
    }

    public static void processOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order) {
        if (canFulfillOrder(warehouse, order)) {
            for (Map.Entry<String, Integer> entry : order.entrySet()) {
                warehouse.put(entry.getKey(), warehouse.get(entry.getKey()) - entry.getValue());
            }
            System.out.println("Замовлення виконано. Залишки на складі: " + warehouse);
        } else {
            System.out.println("Замовлення виконати неможливо. Не вистачає:");
            for (Map.Entry<String, Integer> entry : order.entrySet()) {
                int available = warehouse.getOrDefault(entry.getKey(), 0);
                if (available < entry.getValue()) {
                    System.out.println("  " + entry.getKey() + ": потрібно " + entry.getValue() + ", є " + available);
                }
            }
        }
    }

    private static void task18() {
        task("Завдання 18: Перевірка наявності товарів для замовлення (кошик vs склад)");

        HashMap<String, Integer> warehouse = new HashMap<>();
        warehouse.put("Ноутбук", 5);
        warehouse.put("Мишка", 20);
        warehouse.put("Монітор", 3);

        HashMap<String, Integer> order1 = new HashMap<>();
        order1.put("Ноутбук", 2);
        order1.put("Мишка", 5);

        HashMap<String, Integer> order2 = new HashMap<>();
        order2.put("Монітор", 5);
        order2.put("Клавіатура", 1);
        order2.put("Мишка", 3);

        System.out.println("Замовлення 1: " + order1);
        processOrder(warehouse, order1);
        System.out.println("Замовлення 2: " + order2);
        processOrder(warehouse, order2);
    }

    static class Student {
        private String id;
        private String fullName;
        private double gpa;

        Student(String id, String fullName, double gpa) {
            this.id = id;
            this.fullName = fullName;
            this.gpa = gpa;
        }

        public String getId() {
            return id;
        }

        public String getFullName() {
            return fullName;
        }

        public double getGpa() {
            return gpa;
        }

        public void setGpa(double gpa) {
            this.gpa = gpa;
        }

        @Override
        public String toString() {
            return id + " " + fullName + " (gpa=" + gpa + ")";
        }
    }

    private static void task19() {
        task("Завдання 19: Довідник студентів за номером квитка (HashMap<String, Student>)");

        HashMap<String, Student> registry = new HashMap<>();
        Student[] students = {
                new Student("ST-101", "Коваленко Олена", 85.5),
                new Student("ST-102", "Шевченко Андрій", 55.0),
                new Student("ST-103", "Бондаренко Максим", 48.0),
                new Student("ST-104", "Мельник Ірина", 91.0)
        };
        for (Student s : students) {
            registry.put(s.getId(), s);
        }

        Student found = registry.get("ST-102");
        System.out.println("Знайдено за ID ST-102: " + found);
        found.setGpa(72.0);
        System.out.println("Після оновлення gpa: " + registry.get("ST-102"));

        Iterator<Map.Entry<String, Student>> it = registry.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Student> entry = it.next();
            if (entry.getValue().getGpa() < 60.0) {
                System.out.println("Видалено: " + entry.getValue());
                it.remove();
            }
        }

        System.out.println("Залишилось студентів: " + registry.size());
        for (Student s : registry.values()) {
            System.out.println("  " + s);
        }
    }

    static class Point2D {
        private final int x;
        private final int y;

        Point2D(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Point2D other = (Point2D) o;
            return x == other.x && y == other.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    private static void task20() {
        task("Завдання 20: Власний клас як ключ у HashMap (Point2D з equals() і hashCode())");

        HashMap<Point2D, String> mapCells = new HashMap<>();
        mapCells.put(new Point2D(0, 0), "Ліс");
        mapCells.put(new Point2D(1, 4), "Річка");
        mapCells.put(new Point2D(2, 3), "Місто");
        mapCells.put(new Point2D(5, 5), "Ліс");

        System.out.println("mapCells.get(new Point2D(2, 3)) = " + mapCells.get(new Point2D(2, 3)));
        System.out.println("mapCells.get(new Point2D(9, 9)) = " + mapCells.get(new Point2D(9, 9)));
        System.out.println("Мапа: " + mapCells);
        System.out.println("Пояснення: поля x і y оголошено як final, щоб координати ключа не можна було змінити після додавання в HashMap — "
                + "інакше зміниться hashCode(), і мапа більше не знайде запис за цим ключем.");
    }

    static class ConfigManager {
        private HashMap<String, String> params = new HashMap<>();

        public void setParam(String key, String value) {
            if (key == null || key.isEmpty()) {
                return;
            }
            params.put(key, value);
        }

        public String getParam(String key, String defaultValue) {
            return params.getOrDefault(key, defaultValue);
        }

        public HashMap<String, String> getAllParamsCopy() {
            return new HashMap<>(params);
        }
    }

    private static void task21() {
        task("Завдання 21: Інкапсуляція та захисна копія HashMap (ConfigManager)");

        ConfigManager cfg = new ConfigManager();
        cfg.setParam("theme", "dark");
        cfg.setParam("lang", "uk");
        cfg.setParam("", "ignored");
        cfg.setParam(null, "ignored");

        System.out.println("theme = " + cfg.getParam("theme", "light"));
        System.out.println("fontSize (за замовчуванням) = " + cfg.getParam("fontSize", "14"));

        HashMap<String, String> copy = cfg.getAllParamsCopy();
        copy.clear();
        System.out.println("Розмір копії після clear(): " + copy.size());
        System.out.println("Налаштування всередині cfg: " + cfg.getAllParamsCopy());
    }

    static class Product {
        private String sku;
        private String name;
        private double price;

        Product(String sku, String name, double price) {
            this.sku = sku;
            this.name = name;
            this.price = price;
        }

        public String getSku() {
            return sku;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        @Override
        public String toString() {
            return sku + " " + name + " — " + price + " грн";
        }
    }

    static class StoreCatalog {
        private HashMap<String, Product> productsBySku = new HashMap<>();

        public boolean addProduct(Product p) {
            if (productsBySku.containsKey(p.getSku())) {
                return false;
            }
            productsBySku.put(p.getSku(), p);
            return true;
        }

        public Product findBySku(String sku) {
            return productsBySku.get(sku);
        }

        public int removeExpensive(double maxPrice) {
            int removed = 0;
            Iterator<Map.Entry<String, Product>> it = productsBySku.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Product> entry = it.next();
                if (entry.getValue().getPrice() > maxPrice) {
                    it.remove();
                    removed++;
                }
            }
            return removed;
        }

        public double getAveragePrice() {
            if (productsBySku.isEmpty()) {
                return 0.0;
            }
            double sum = 0;
            for (Product p : productsBySku.values()) {
                sum += p.getPrice();
            }
            return sum / productsBySku.size();
        }

        public int size() {
            return productsBySku.size();
        }
    }

    private static void task22() {
        task("Завдання 22: Композиція — Інтернет-магазин (StoreCatalog + Product)");

        StoreCatalog catalog = new StoreCatalog();
        System.out.println("Додано SKU-1: " + catalog.addProduct(new Product("SKU-1", "Ноутбук", 28000.0)));
        System.out.println("Додано SKU-2: " + catalog.addProduct(new Product("SKU-2", "Мишка", 800.0)));
        System.out.println("Додано SKU-3: " + catalog.addProduct(new Product("SKU-3", "Клавіатура", 2500.0)));
        System.out.println("Додано дублікат SKU-2: " + catalog.addProduct(new Product("SKU-2", "Інша мишка", 900.0)));

        System.out.println("Пошук SKU-3: " + catalog.findBySku("SKU-3"));
        System.out.println("Пошук SKU-9: " + catalog.findBySku("SKU-9"));
        System.out.println("Середня ціна: " + f(catalog.getAveragePrice()) + " грн");

        int removed = catalog.removeExpensive(5000.0);
        System.out.println("Видалено дорожчих за 5000: " + removed);
        System.out.println("Залишилось товарів: " + catalog.size());
        System.out.println("Середня ціна: " + f(catalog.getAveragePrice()) + " грн");
    }

    static abstract class Shape {
        private String id;

        Shape(String id) {
            this.id = id;
        }

        public String getId() {
            return id;
        }

        public abstract double getArea();
    }

    static class Circle extends Shape {
        private double radius;

        Circle(String id, double radius) {
            super(id);
            this.radius = radius;
        }

        @Override
        public double getArea() {
            return Math.PI * radius * radius;
        }
    }

    static class Rectangle extends Shape {
        private double width;
        private double height;

        Rectangle(String id, double width, double height) {
            super(id);
            this.width = width;
            this.height = height;
        }

        @Override
        public double getArea() {
            return width * height;
        }
    }

    private static void task23() {
        task("Завдання 23: Поліморфізм — Реєстр геометричних фігур (HashMap<String, Shape>)");

        HashMap<String, Shape> canvas = new HashMap<>();
        Shape[] shapes = {
                new Circle("C-1", 3.0),
                new Circle("C-2", 1.5),
                new Rectangle("R-1", 5.0, 4.0),
                new Rectangle("R-2", 2.0, 3.0)
        };
        for (Shape s : shapes) {
            canvas.put(s.getId(), s);
        }

        Shape c1 = canvas.get("C-1");
        System.out.println("Фігура C-1, площа = " + f(c1.getArea()));

        double total = 0;
        for (Shape s : canvas.values()) {
            total += s.getArea();
        }
        System.out.println("Сумарна площа: " + f(total));

        Iterator<Map.Entry<String, Shape>> it = canvas.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Shape> entry = it.next();
            if (entry.getValue().getArea() < 15.0) {
                System.out.println("Видалено " + entry.getKey() + " (площа " + f(entry.getValue().getArea()) + ")");
                it.remove();
            }
        }
        System.out.println("Залишилось фігур: " + canvas.size());
    }

    interface Command {
        void execute();
    }

    static class HelpCommand implements Command {
        @Override
        public void execute() {
            System.out.println("Доступні команди: /help, /status, /version");
        }
    }

    static class StatusCommand implements Command {
        @Override
        public void execute() {
            System.out.println("Статус: система працює нормально");
        }
    }

    static class VersionCommand implements Command {
        @Override
        public void execute() {
            System.out.println("Версія: 1.0.0");
        }
    }

    private static void task24() {
        task("Завдання 24: Поліморфізм — Обробники команд (HashMap<String, Command>)");

        HashMap<String, Command> commands = new HashMap<>();
        commands.put("/help", new HelpCommand());
        commands.put("/status", new StatusCommand());
        commands.put("/version", new VersionCommand());

        String[] input = {"/help", "/status", "/unknown", "/version"};
        for (String name : input) {
            System.out.println("> " + name);
            Command cmd = commands.get(name);
            if (cmd != null) {
                cmd.execute();
            } else {
                System.out.println("Невідома команда: " + name);
            }
        }
    }

    public static void addStudentToGroup(HashMap<String, ArrayList<String>> groups, String groupName, String studentName) {
        if (!groups.containsKey(groupName)) {
            groups.put(groupName, new ArrayList<>());
        }
        groups.get(groupName).add(studentName);
    }

    private static void task25() {
        task("Завдання 25: Групування студентів за номером групи (HashMap<String, ArrayList<String>>)");

        HashMap<String, ArrayList<String>> groups = new HashMap<>();
        addStudentToGroup(groups, "КН-11", "Коваленко");
        addStudentToGroup(groups, "КН-12", "Шевченко");
        addStudentToGroup(groups, "ІПЗ-11", "Бондаренко");
        addStudentToGroup(groups, "КН-11", "Мельник");
        addStudentToGroup(groups, "ІПЗ-11", "Ткаченко");
        addStudentToGroup(groups, "КН-12", "Кравченко");

        for (Map.Entry<String, ArrayList<String>> entry : groups.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " — студентів: " + entry.getValue().size());
        }
    }

    public static void registerVisitor(HashMap<String, HashSet<String>> map, String event, String visitor) {
        if (!map.containsKey(event)) {
            map.put(event, new HashSet<>());
        }
        map.get(event).add(visitor);
    }

    private static void task26() {
        task("Завдання 26: Теги статей та унікальні учасники подій (HashMap<String, HashSet<String>>)");

        HashMap<String, HashSet<String>> eventVisitors = new HashMap<>();
        registerVisitor(eventVisitors, "Java Meetup", "Олег");
        registerVisitor(eventVisitors, "Java Meetup", "Анна");
        registerVisitor(eventVisitors, "Java Meetup", "Олег");
        registerVisitor(eventVisitors, "Java Meetup", "Максим");
        registerVisitor(eventVisitors, "Hackathon", "Анна");
        registerVisitor(eventVisitors, "Hackathon", "Ірина");
        registerVisitor(eventVisitors, "Hackathon", "Максим");
        registerVisitor(eventVisitors, "Hackathon", "Ірина");

        System.out.println("Java Meetup: " + eventVisitors.get("Java Meetup") + " (" + eventVisitors.get("Java Meetup").size() + ")");
        System.out.println("Hackathon: " + eventVisitors.get("Hackathon") + " (" + eventVisitors.get("Hackathon").size() + ")");

        HashSet<String> common = new HashSet<>(eventVisitors.get("Java Meetup"));
        common.retainAll(eventVisitors.get("Hackathon"));
        System.out.println("Спільні відвідувачі: " + common);
    }

    static class Vector2D {
        private double x;
        private double y;

        Vector2D(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double length() {
            return Math.sqrt(x * x + y * y);
        }

        @Override
        public String toString() {
            return "(" + x + "; " + y + ")";
        }
    }

    private static void task27() {
        task("Завдання 27: Математичний аналіз — Словник довжин векторів (HashMap<String, Vector2D>)");

        HashMap<String, Vector2D> vectors = new HashMap<>();
        vectors.put("v1", new Vector2D(3, 4));
        vectors.put("v2", new Vector2D(1, 1));
        vectors.put("v3", new Vector2D(-6, 8));
        vectors.put("v4", new Vector2D(0, 2.5));
        vectors.put("v5", new Vector2D(5, -12));

        String maxName = null;
        double maxLength = 0;
        HashMap<String, Double> lengths = new HashMap<>();
        for (Map.Entry<String, Vector2D> entry : vectors.entrySet()) {
            double len = entry.getValue().length();
            lengths.put(entry.getKey(), len);
            if (maxName == null || len > maxLength) {
                maxName = entry.getKey();
                maxLength = len;
            }
        }

        System.out.println("Вектор із максимальною довжиною: " + maxName + " " + vectors.get(maxName) + ", довжина = " + f(maxLength));
        System.out.println("Довжини векторів:");
        printDoubleMap(lengths);
    }

    static class Transaction {
        private String client;
        private double amount;

        Transaction(String client, double amount) {
            this.client = client;
            this.amount = amount;
        }

        public String getClient() {
            return client;
        }

        public double getAmount() {
            return amount;
        }
    }

    private static void task28() {
        task("Завдання 28: Аналітика банківських транзакцій по клієнтах");

        ArrayList<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("Олег", 5000.0));
        transactions.add(new Transaction("Анна", 12000.0));
        transactions.add(new Transaction("Олег", -1500.0));
        transactions.add(new Transaction("Ірина", 3000.0));
        transactions.add(new Transaction("Анна", -4000.0));
        transactions.add(new Transaction("Ірина", -500.0));
        transactions.add(new Transaction("Олег", 2000.0));
        transactions.add(new Transaction("Анна", 1500.0));

        HashMap<String, Double> finalBalances = new HashMap<>();
        HashMap<String, Integer> txCounts = new HashMap<>();
        for (Transaction t : transactions) {
            finalBalances.put(t.getClient(), finalBalances.getOrDefault(t.getClient(), 0.0) + t.getAmount());
            txCounts.put(t.getClient(), txCounts.getOrDefault(t.getClient(), 0) + 1);
        }

        String richest = null;
        double richestBalance = 0;
        for (Map.Entry<String, Double> entry : finalBalances.entrySet()) {
            System.out.println("  " + entry.getKey() + ": баланс " + f(entry.getValue()) + " грн, операцій: " + txCounts.get(entry.getKey()));
            if (richest == null || entry.getValue() > richestBalance) {
                richest = entry.getKey();
                richestBalance = entry.getValue();
            }
        }
        System.out.println("Найбільший баланс: " + richest + " — " + f(richestBalance) + " грн");
    }

    public static boolean craftItem(HashMap<String, Integer> inv, HashMap<String, Integer> recipe) {
        for (Map.Entry<String, Integer> entry : recipe.entrySet()) {
            if (inv.getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                return false;
            }
        }
        for (Map.Entry<String, Integer> entry : recipe.entrySet()) {
            inv.put(entry.getKey(), inv.get(entry.getKey()) - entry.getValue());
        }
        Iterator<Map.Entry<String, Integer>> it = inv.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() == 0) {
                it.remove();
            }
        }
        return true;
    }

    private static void task29() {
        task("Завдання 29: Ігровий інвентар та рецепти крафту (HashMap<String, Integer>)");

        HashMap<String, Integer> inventory = new HashMap<>();
        inventory.put("Wood", 5);
        inventory.put("Iron", 3);
        inventory.put("Coal", 2);

        HashMap<String, Integer> swordRecipe = new HashMap<>();
        swordRecipe.put("Iron", 2);
        swordRecipe.put("Wood", 1);

        System.out.println("Інвентар до крафту: " + inventory);
        System.out.println("Крафт меча №1: " + craftItem(inventory, swordRecipe));
        System.out.println("Інвентар: " + inventory);
        System.out.println("Крафт меча №2: " + craftItem(inventory, swordRecipe));
        System.out.println("Інвентар: " + inventory);
    }

    public static void runFinalSummary() {
        HashMap<String, Product> productIndex = new HashMap<>();
        productIndex.put("SKU-1", new Product("SKU-1", "Ноутбук", 28000.0));
        productIndex.put("SKU-2", new Product("SKU-2", "Мишка", 800.0));
        productIndex.put("SKU-3", new Product("SKU-3", "Клавіатура", 2500.0));
        productIndex.put("SKU-4", new Product("SKU-4", "Кабель", 150.0));
        System.out.println("Індекс товарів за артикулом: " + productIndex.get("SKU-3"));

        String[] tags = {"техніка", "аксесуар", "техніка", "аксесуар", "техніка", "знижка"};
        HashMap<String, Integer> tagCounts = new HashMap<>();
        for (String tag : tags) {
            tagCounts.put(tag, tagCounts.getOrDefault(tag, 0) + 1);
        }
        System.out.println("Частотний лічильник тегів: " + tagCounts);

        System.out.println("Обхід через entrySet():");
        for (Map.Entry<String, Product> entry : productIndex.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue().getName());
        }

        Iterator<Map.Entry<String, Product>> it = productIndex.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Product> entry = it.next();
            if (entry.getValue().getPrice() < 500.0) {
                it.remove();
            }
        }
        System.out.println("Після видалення дешевших за 500 через Iterator: " + productIndex.keySet());

        ConfigManager cfg = new ConfigManager();
        cfg.setParam("mode", "demo");
        HashMap<String, String> copy = cfg.getAllParamsCopy();
        copy.clear();
        System.out.println("Захисна копія: розмір копії " + copy.size() + ", у cfg залишилось " + cfg.getAllParamsCopy().size());

        HashMap<String, Command> commands = new HashMap<>();
        commands.put("/help", new HelpCommand());
        commands.put("/version", new VersionCommand());
        for (Command cmd : commands.values()) {
            cmd.execute();
        }
    }

    private static void task30() {
        task("Завдання 30: Фінальний підсумок практики");

        runFinalSummary();
    }
}