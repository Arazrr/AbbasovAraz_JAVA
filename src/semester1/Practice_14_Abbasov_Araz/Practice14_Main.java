package semester1.Practice_14_Abbasov_Araz;

import java.time.DayOfWeek;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;

public class Practice14_Main {

    static long naiveOps = 0;
    static long fastOps = 0;
    static long fibNaiveCalls = 0;
    static long fibMemoCalls = 0;

    public static void main(String[] args) throws InterruptedException {

        System.out.println("\nЗавдання 1");
        String[] cities1 = {"Київ", "Львів", "Одеса", "Дніпро", "Харків", "Вінниця"};
        int[] people1 = {2950, 720, 1010, 980, 1420, 370};
        Map<String, Integer> hashMap1 = new HashMap<>();
        Map<String, Integer> linkedMap1 = new LinkedHashMap<>();
        Map<String, Integer> treeMap1 = new TreeMap<>();
        for (int i = 0; i < cities1.length; i++) {
            hashMap1.put(cities1[i], people1[i]);
            linkedMap1.put(cities1[i], people1[i]);
            treeMap1.put(cities1[i], people1[i]);
        }
        System.out.println("HashMap: " + hashMap1);
        System.out.println("LinkedHashMap: " + linkedMap1);
        System.out.println("TreeMap: " + treeMap1);
        System.out.println("HashMap - порядок залежить від хеш-кодів, тому він хаотичний");
        System.out.println("LinkedHashMap - порядок такий самий, як при додаванні");
        System.out.println("TreeMap - ключі відсортовані за алфавітом");

        System.out.println("\nЗавдання 2");
        LinkedHashMap<String, Double> goods2 = new LinkedHashMap<>();
        goods2.put("Ноутбук", 32500.0);
        goods2.put("Миша", 650.0);
        goods2.put("Клавіатура", 1800.0);
        goods2.put("Монітор", 8900.0);
        goods2.put("Навушники", 2400.0);
        System.out.println("Назви товарів (keySet):");
        for (String name : goods2.keySet()) {
            System.out.println(name);
        }
        double total2 = 0;
        for (double price : goods2.values()) {
            total2 += price;
        }
        System.out.println("Сумарна вартість (values): " + total2);
        String maxName2 = null;
        double maxPrice2 = 0;
        for (Map.Entry<String, Double> entry : goods2.entrySet()) {
            if (entry.getValue() > maxPrice2) {
                maxPrice2 = entry.getValue();
                maxName2 = entry.getKey();
            }
        }
        System.out.println("Найдорожчий товар (entrySet): " + maxName2 + " - " + maxPrice2);
        Object obj2 = goods2;
        System.out.println("map instanceof Map: " + (obj2 instanceof Map));
        System.out.println("map instanceof Collection: " + (obj2 instanceof Collection));
        System.out.println("Collection c = map; не компілюється, бо Map не наслідує Collection");

        System.out.println("\nЗавдання 3");
        Map<String, String> accessMap3 = new LinkedHashMap<>(16, 0.75f, true);
        accessMap3.put("home", "Головна");
        accessMap3.put("catalog", "Каталог");
        accessMap3.put("cart", "Кошик");
        accessMap3.put("profile", "Профіль");
        System.out.println("Порядок до читання: " + accessMap3.keySet());
        accessMap3.get("home");
        accessMap3.get("catalog");
        System.out.println("Порядок після get(home) і get(catalog): " + accessMap3.keySet());
        System.out.println("Найстаріший елемент: " + accessMap3.keySet().iterator().next());

        System.out.println("\nЗавдання 4");
        Map<Integer, String> lruCache4 = new LinkedHashMap<>(4, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;
            }
        };
        lruCache4.put(1, "один");
        lruCache4.put(2, "два");
        lruCache4.put(3, "три");
        lruCache4.get(1);
        lruCache4.put(4, "чотири");
        System.out.println("Кеш після додавання ключа 4: " + lruCache4);
        System.out.println("Ключ 2 витіснено: " + !lruCache4.containsKey(2));
        System.out.println("Ключ 1 залишився: " + lruCache4.containsKey(1));

        System.out.println("\nЗавдання 5");
        NavigableMap<Integer, String> timeline5 = new TreeMap<>();
        timeline5.put(1995, "Java 1.0");
        timeline5.put(2004, "Java 5 (Generics)");
        timeline5.put(2014, "Java 8 (Lambdas)");
        timeline5.put(2018, "Java 11 LTS");
        timeline5.put(2021, "Java 17 LTS");
        timeline5.put(2023, "Java 21 LTS");
        System.out.println("firstKey: " + timeline5.firstKey());
        System.out.println("lastKey: " + timeline5.lastKey());
        System.out.println("floorKey(2015): " + timeline5.floorKey(2015));
        System.out.println("ceilingKey(2015): " + timeline5.ceilingKey(2015));
        System.out.println("subMap(2004 .. 2021): " + timeline5.subMap(2004, true, 2021, true));

        System.out.println("\nЗавдання 6");
        TreeMap<Integer, String> leaders6 = new TreeMap<>(Collections.reverseOrder());
        leaders6.put(2400, "Олег");
        leaders6.put(1800, "Марина");
        leaders6.put(1500, "Ігор");
        leaders6.put(2000, "Софія");
        leaders6.put(1200, "Назар");
        System.out.println("Таблиця лідерів: " + leaders6);
        System.out.println("Діапазон 2000 .. 1500: " + leaders6.subMap(2000, true, 1500, true));
        TreeMap<String, Integer> words6 = new TreeMap<>(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        words6.put("banana", 1);
        words6.put("fig", 2);
        words6.put("apple", 3);
        words6.put("kiwi", 4);
        words6.put("cat", 5);
        words6.put("plum", 6);
        System.out.println("Сортування за довжиною, потім за алфавітом: " + words6);

        System.out.println("\nЗавдання 7");
        HashMap<String, Integer> scores7 = new HashMap<>();
        scores7.put("Анна", 85);
        scores7.put("Богдан", 72);
        scores7.put("Віра", 96);
        scores7.put("Денис", 60);
        System.out.println("Бал Анни: " + scores7.getOrDefault("Анна", 0));
        System.out.println("Бал Едуарда (його немає): " + scores7.getOrDefault("Едуард", 0));
        scores7.putIfAbsent("Резервний", 50);
        scores7.putIfAbsent("Анна", 10);
        System.out.println("Після putIfAbsent: " + scores7);
        Map<String, List<Integer>> grades7 = new HashMap<>();
        grades7.computeIfAbsent("Анна", k -> new ArrayList<>()).add(90);
        grades7.computeIfAbsent("Анна", k -> new ArrayList<>()).add(95);
        grades7.computeIfAbsent("Богдан", k -> new ArrayList<>()).add(70);
        System.out.println("Оцінки (computeIfAbsent): " + grades7);
        scores7.replaceAll((k, v) -> Math.min(100, v + 5));
        System.out.println("Після бонусу +5: " + scores7);

        System.out.println("\nЗавдання 8");
        NavigableMap<Double, String> tariffs8 = new TreeMap<>();
        tariffs8.put(99.0, "Старт");
        tariffs8.put(149.0, "Базовий");
        tariffs8.put(249.0, "Стандарт");
        tariffs8.put(399.0, "Плюс");
        tariffs8.put(599.0, "Преміум");
        tariffs8.put(899.0, "Максимум");
        System.out.println("Дешевше 300 грн: " + tariffs8.headMap(300.0, false));
        System.out.println("Від 399 грн: " + tariffs8.tailMap(399.0, true));
        NavigableMap<Double, String> desc8 = tariffs8.descendingMap();
        System.out.println("descendingMap: " + desc8);
        desc8.put(1199.0, "Ультра");
        System.out.println("Додали 1199.0 у descendingMap, оригінал: " + tariffs8);


        System.out.println("\nЗавдання 9");
        EnumMap<OrderStatus, Integer> statusStats9 = new EnumMap<>(OrderStatus.class);
        for (OrderStatus status : OrderStatus.values()) {
            statusStats9.put(status, 0);
        }
        OrderStatus[] orders9 = {
                OrderStatus.NEW, OrderStatus.DELIVERED, OrderStatus.SHIPPED, OrderStatus.NEW,
                OrderStatus.CANCELLED, OrderStatus.PROCESSING, OrderStatus.DELIVERED,
                OrderStatus.DELIVERED, OrderStatus.NEW, OrderStatus.SHIPPED
        };
        updateStatusStats(statusStats9, orders9);
        for (Map.Entry<OrderStatus, Integer> entry : statusStats9.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("\nЗавдання 10");
        EnumMap<DayOfWeek, ArrayList<String>> schedule10 = new EnumMap<>(DayOfWeek.class);
        schedule10.computeIfAbsent(DayOfWeek.WEDNESDAY, d -> new ArrayList<>()).add("Java");
        schedule10.computeIfAbsent(DayOfWeek.MONDAY, d -> new ArrayList<>()).add("Математика");
        schedule10.computeIfAbsent(DayOfWeek.FRIDAY, d -> new ArrayList<>()).add("Бази даних");
        schedule10.computeIfAbsent(DayOfWeek.MONDAY, d -> new ArrayList<>()).add("Англійська");
        schedule10.computeIfAbsent(DayOfWeek.WEDNESDAY, d -> new ArrayList<>()).add("Алгоритми");
        for (Map.Entry<DayOfWeek, ArrayList<String>> entry : schedule10.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\nЗавдання 11");
        testNullSupport();

        System.out.println("\nЗавдання 12");
        ConcurrentHashMap<String, Integer> wordFreq12 = new ConcurrentHashMap<>();
        String[] tags12 = {"java", "map", "generics", "java", "big-o", "map", "java"};
        wordFreq12.putIfAbsent("kotlin", 1);
        wordFreq12.putIfAbsent("kotlin", 99);
        System.out.println("kotlin після двох putIfAbsent: " + wordFreq12.get("kotlin"));
        for (String tag : tags12) {
            wordFreq12.merge(tag, 1, Integer::sum);
        }
        System.out.println("Частоти після merge: " + wordFreq12);
        wordFreq12.compute("java", (k, v) -> v == null ? 0 : v * 10);
        System.out.println("java після compute: " + wordFreq12.get("java"));

        System.out.println("\nЗавдання 13");
        Properties props13 = new Properties();
        props13.setProperty("db.host", "localhost");
        props13.setProperty("db.port", "5432");
        props13.setProperty("app.mode", "dev");
        System.out.println("db.host = " + props13.getProperty("db.host", "none"));
        System.out.println("db.user = " + props13.getProperty("db.user", "root (значення за замовчуванням)"));
        Map<String, Integer> hashMap13 = new HashMap<>();
        hashMap13.put(new String("KEY"), 1);
        hashMap13.put(new String("KEY"), 2);
        Map<String, Integer> identityMap13 = new IdentityHashMap<>();
        identityMap13.put(new String("KEY"), 1);
        identityMap13.put(new String("KEY"), 2);
        System.out.println("Розмір HashMap: " + hashMap13.size());
        System.out.println("Розмір IdentityHashMap: " + identityMap13.size() + " (порівнюються посилання через ==)");
        WeakHashMap<String, String> weakMap13 = new WeakHashMap<>();
        String temp13 = new String("temp");
        weakMap13.put(temp13, "ключ без літерала");
        weakMap13.put("literal", "ключ з String Pool");
        System.out.println("WeakHashMap до GC: " + weakMap13.size());
        temp13 = null;
        System.gc();
        Thread.sleep(200);
        System.out.println("WeakHashMap після GC: " + weakMap13.size());
        System.out.println("Ключ new String(\"temp\") не має сильних посилань, тому GC може його прибрати");
        System.out.println("Літерал лежить у String Pool, на нього завжди є посилання, тому він залишається");

        System.out.println("\nЗавдання 14");
        Hashtable<String, Integer> hashtable14 = new Hashtable<>();
        ConcurrentHashMap<String, Integer> concurrent14 = new ConcurrentHashMap<>();
        try {
            hashtable14.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("Hashtable: null-ключ -> NullPointerException");
        }
        try {
            hashtable14.put("a", null);
        } catch (NullPointerException e) {
            System.out.println("Hashtable: null-значення -> NullPointerException");
        }
        try {
            concurrent14.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap: null-ключ -> NullPointerException");
        }
        try {
            concurrent14.put("a", null);
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap: null-значення -> NullPointerException");
        }
        long start14 = System.nanoTime();
        for (int i = 0; i < 100_000; i++) {
            hashtable14.put("key" + i, i);
            hashtable14.get("key" + i);
        }
        long hashtableTime14 = System.nanoTime() - start14;
        start14 = System.nanoTime();
        for (int i = 0; i < 100_000; i++) {
            concurrent14.put("key" + i, i);
            concurrent14.get("key" + i);
        }
        long concurrentTime14 = System.nanoTime() - start14;
        System.out.println("Hashtable: " + hashtableTime14 / 1_000_000.0 + " мс");
        System.out.println("ConcurrentHashMap: " + concurrentTime14 / 1_000_000.0 + " мс");
        System.out.println("Hashtable блокує всю таблицю на кожному методі (synchronized), а ConcurrentHashMap блокує лише окремі бакети й використовує CAS, тому він швидше працює в багатопотоковому коді і є сучасним стандартом");

        System.out.println("\nЗавдання 15");
        ConcurrentHashMap<String, Integer> endpointHits15 = new ConcurrentHashMap<>();
        Thread[] threads15 = new Thread[4];
        for (int i = 0; i < threads15.length; i++) {
            threads15[i] = new Thread(() -> {
                for (int n = 0; n < 10_000; n++) {
                    endpointHits15.merge("/api/orders", 1, Integer::sum);
                }
            });
            threads15[i].start();
        }
        for (Thread thread : threads15) {
            thread.join();
        }
        System.out.println("Значення /api/orders: " + endpointHits15.get("/api/orders"));

        System.out.println("\nЗавдання 16");
        MutableKey key16 = new MutableKey("A1");
        Map<MutableKey, String> map16 = new HashMap<>();
        map16.put(key16, "значення");
        System.out.println("get до зміни ключа: " + map16.get(key16));
        key16.setCode("B2");
        System.out.println("get після зміни ключа: " + map16.get(key16));
        System.out.println("Розмір мапи: " + map16.size() + " (запис залишився у старому бакеті)");
        Map<ImmutableKey, String> safeMap16 = new HashMap<>();
        ImmutableKey safeKey16 = new ImmutableKey("A1");
        safeMap16.put(safeKey16, "значення");
        System.out.println("Незмінний ключ: " + safeMap16.get(new ImmutableKey("A1")));

        System.out.println("\nЗавдання 17");
        Repository<Integer, String> students17 = new Repository<>();
        students17.save(1, "Анна");
        students17.save(2, "Богдан");
        students17.save(3, "Віра");
        System.out.println("findById(2): " + students17.findById(2));
        System.out.println("deleteById(1): " + students17.deleteById(1));
        System.out.println("deleteById(10): " + students17.deleteById(10));
        System.out.println("Студенти: " + students17.findAllSnapshot());
        Repository<String, Double> rates17 = new Repository<>();
        rates17.save("USD", 41.5);
        rates17.save("EUR", 45.2);
        rates17.save("PLN", 10.3);
        System.out.println("findById(EUR): " + rates17.findById("EUR"));
        System.out.println("Курси: " + rates17.findAllSnapshot());
        Map<String, Double> copy17 = rates17.findAllSnapshot();
        copy17.put("GBP", 52.0);
        System.out.println("Після зміни копії оригінал: " + rates17.findAllSnapshot());

        System.out.println("\nЗавдання 18");
        Map<String, String> groups18 = new LinkedHashMap<>();
        groups18.put("Анна", "ІПЗ-11");
        groups18.put("Богдан", "ІПЗ-12");
        groups18.put("Віра", "ІПЗ-11");
        groups18.put("Денис", "ІПЗ-12");
        System.out.println("Було: " + groups18);
        System.out.println("Стало: " + invertMap(groups18));

        System.out.println("\nЗавдання 19");
        Map<String, Integer> stringKeys19 = new HashMap<>();
        stringKeys19.put("banana", 3);
        stringKeys19.put("apple", 5);
        stringKeys19.put("cherry", 1);
        Map<Integer, String> intKeys19 = new HashMap<>();
        intKeys19.put(42, "сорок два");
        intKeys19.put(7, "сім");
        intKeys19.put(100, "сто");
        System.out.println("sortByKey (String): " + sortByKey(stringKeys19));
        System.out.println("findMaxKey (String): " + findMaxKey(stringKeys19));
        System.out.println("sortByKey (Integer): " + sortByKey(intKeys19));
        System.out.println("findMaxKey (Integer): " + findMaxKey(intKeys19));

        System.out.println("\nЗавдання 20");
        Map<String, Integer> sales20 = new LinkedHashMap<>();
        sales20.put("Ноутбуки", 14);
        sales20.put("Телефони", 40);
        sales20.put("Планшети", 22);
        Map<Integer, Double> transactions20 = new LinkedHashMap<>();
        transactions20.put(1001, 1500.5);
        transactions20.put(1002, 320.0);
        transactions20.put(1003, 8999.99);
        System.out.println("Сума продажів: " + sumValues(sales20));
        System.out.println("Найбільші продажі: " + findKeyWithMaxValue(sales20));
        System.out.println("Сума транзакцій: " + sumValues(transactions20));
        System.out.println("Найбільша транзакція: " + findKeyWithMaxValue(transactions20));

        System.out.println("\nЗавдання 21");
        FrequencyCounter<String> wordCounter21 = new FrequencyCounter<>();
        String[] sentence21 = "to be or not to be that is the question".split(" ");
        for (String word : sentence21) {
            wordCounter21.record(word);
        }
        System.out.println("Кількість 'be': " + wordCounter21.getCount("be"));
        System.out.println("Кількість 'java': " + wordCounter21.getCount("java"));
        System.out.println("Найчастіше слово: " + wordCounter21.getMostFrequent());
        System.out.println("Відсортовано: " + FrequencyCounter.toSortedMap(wordCounter21));
        FrequencyCounter<Character> charCounter21 = new FrequencyCounter<>();
        for (char c : "hello world".toCharArray()) {
            if (c != ' ') {
                charCounter21.record(c);
            }
        }
        System.out.println("Кількість 'l': " + charCounter21.getCount('l'));
        System.out.println("Найчастіший символ: " + charCounter21.getMostFrequent());
        System.out.println("Відсортовано: " + FrequencyCounter.toSortedMap(charCounter21));

        System.out.println("\nЗавдання 22");
        Map<String, Integer> m22a = new LinkedHashMap<>();
        m22a.put("a", 1);
        m22a.put("b", 2);
        Map<Integer, Double> m22b = new LinkedHashMap<>();
        m22b.put(1, 1.5);
        m22b.put(2, 2.5);
        Map<DayOfWeek, Long> m22c = new EnumMap<>(DayOfWeek.class);
        m22c.put(DayOfWeek.MONDAY, 100L);
        m22c.put(DayOfWeek.FRIDAY, 250L);
        printNumericMap(m22a);
        printNumericMap(m22b);
        printNumericMap(m22c);
        Map<Object, Number> target22 = new HashMap<>();
        copyEntries(m22a, target22);
        System.out.println("Map<String, Integer> скопійовано у Map<Object, Number>: " + target22);

        System.out.println("\nЗавдання 23");
        Map<String, Integer> first23 = new LinkedHashMap<>();
        first23.put("яблука", 10);
        first23.put("груші", 5);
        Map<String, Integer> second23 = new LinkedHashMap<>();
        second23.put("груші", 7);
        second23.put("сливи", 3);
        System.out.println("Суми: " + mergeMaps(first23, second23, Integer::sum));
        Map<String, String> firstText23 = new LinkedHashMap<>();
        firstText23.put("Анна", "Java");
        firstText23.put("Богдан", "Python");
        Map<String, String> secondText23 = new LinkedHashMap<>();
        secondText23.put("Анна", "SQL");
        secondText23.put("Віра", "C++");
        System.out.println("Об'єднання рядків: " + mergeMaps(firstText23, secondText23, (a, b) -> a + ", " + b));

        System.out.println("\nЗавдання 24");
        Map<String, Double> prices24 = new LinkedHashMap<>();
        prices24.put("Телефон", 12000.0);
        prices24.put("Чохол", 350.0);
        prices24.put("Ноутбук", 28000.0);
        prices24.put("Кабель", 150.0);
        prices24.put("Планшет", 9500.0);
        System.out.println("Дорожчі за 500: " + filterMap(prices24, e -> e.getValue() > 500.0));
        System.out.println("Вихідна мапа: " + prices24);
        Map<Integer, String> names24 = new LinkedHashMap<>();
        names24.put(1, "один");
        names24.put(2, "два");
        names24.put(3, "три");
        names24.put(4, "чотири");
        System.out.println("Парні ключі: " + filterMap(names24, e -> e.getKey() % 2 == 0));
        System.out.println("Вихідна мапа: " + names24);

        System.out.println("\nЗавдання 25");
        int[] nums25 = new int[5000];
        for (int i = 0; i < nums25.length; i++) {
            nums25[i] = i * 2;
        }
        int target25 = nums25[4998] + nums25[4999];
        long t25 = System.nanoTime();
        int[] resNaive25 = twoSumNaive(nums25, target25);
        long naiveTime25 = System.nanoTime() - t25;
        t25 = System.nanoTime();
        int[] resFast25 = twoSumFast(nums25, target25);
        long fastTime25 = System.nanoTime() - t25;
        System.out.println("Ціль: " + target25);
        System.out.println("Наївний O(n^2): індекси " + resNaive25[0] + " і " + resNaive25[1] + ", операцій: " + naiveOps + ", час: " + naiveTime25 / 1_000_000.0 + " мс");
        System.out.println("HashMap O(n): індекси " + resFast25[0] + " і " + resFast25[1] + ", операцій: " + fastOps + ", час: " + fastTime25 / 1_000_000.0 + " мс");

        System.out.println("\nЗавдання 26");
        List<Integer> list26 = new ArrayList<>();
        Map<Integer, Boolean> map26 = new HashMap<>();
        for (int i = 0; i < 50_000; i++) {
            list26.add(i);
            map26.put(i, true);
        }
        int foundList26 = 0;
        long t26 = System.nanoTime();
        for (int i = 0; i < 10_000; i++) {
            int value = (i % 2 == 0) ? 25_000 + i : 60_000 + i;
            if (list26.contains(value)) {
                foundList26++;
            }
        }
        double listTime26 = (System.nanoTime() - t26) / 1_000_000.0;
        int foundMap26 = 0;
        t26 = System.nanoTime();
        for (int i = 0; i < 10_000; i++) {
            int value = (i % 2 == 0) ? 25_000 + i : 60_000 + i;
            if (map26.containsKey(value)) {
                foundMap26++;
            }
        }
        double mapTime26 = (System.nanoTime() - t26) / 1_000_000.0;
        System.out.println("ArrayList.contains: знайдено " + foundList26 + ", час " + listTime26 + " мс");
        System.out.println("HashMap.containsKey: знайдено " + foundMap26 + ", час " + mapTime26 + " мс");
        System.out.println("Прискорення: у " + listTime26 / mapTime26 + " раз");
        System.out.println("ArrayList це O(m * n), бо кожен пошук проходить список, а HashMap - це O(m), бо кожен пошук O(1)");

        System.out.println("\nЗавдання 27");
        Random random27 = new Random(42);
        int[] ids27a = new int[20_000];
        int[] ids27b = new int[20_000];
        for (int i = 0; i < ids27a.length; i++) {
            ids27a[i] = random27.nextInt(40_000);
            ids27b[i] = random27.nextInt(40_000);
        }
        int common27Naive = 0;
        long t27 = System.nanoTime();
        for (int i = 0; i < ids27a.length; i++) {
            for (int j = 0; j < ids27b.length; j++) {
                if (ids27a[i] == ids27b[j]) {
                    common27Naive++;
                    break;
                }
            }
        }
        double naiveTime27 = (System.nanoTime() - t27) / 1_000_000.0;
        int common27Fast = 0;
        t27 = System.nanoTime();
        Set<Integer> set27 = new HashSet<>();
        for (int id : ids27b) {
            set27.add(id);
        }
        for (int id : ids27a) {
            if (set27.contains(id)) {
                common27Fast++;
            }
        }
        double fastTime27 = (System.nanoTime() - t27) / 1_000_000.0;
        System.out.println("Вкладений цикл O(n * m): збігів " + common27Naive + ", час " + naiveTime27 + " мс");
        System.out.println("HashSet O(n + m): збігів " + common27Fast + ", час " + fastTime27 + " мс");
        System.out.println("Результати однакові: " + (common27Naive == common27Fast));

        System.out.println("\nЗавдання 28");
        Random random28 = new Random(7);
        int[] keys28 = new int[100_000];
        for (int i = 0; i < keys28.length; i++) {
            keys28[i] = random28.nextInt();
        }
        Map<Integer, Integer> hashMap28 = new HashMap<>();
        Map<Integer, Integer> treeMap28 = new TreeMap<>();
        long t28 = System.nanoTime();
        for (int key : keys28) {
            hashMap28.put(key, key);
        }
        double hashPut28 = (System.nanoTime() - t28) / 1_000_000.0;
        t28 = System.nanoTime();
        for (int key : keys28) {
            hashMap28.get(key);
        }
        double hashGet28 = (System.nanoTime() - t28) / 1_000_000.0;
        t28 = System.nanoTime();
        for (int key : keys28) {
            treeMap28.put(key, key);
        }
        double treePut28 = (System.nanoTime() - t28) / 1_000_000.0;
        t28 = System.nanoTime();
        for (int key : keys28) {
            treeMap28.get(key);
        }
        double treeGet28 = (System.nanoTime() - t28) / 1_000_000.0;
        System.out.println("HashMap: put " + hashPut28 + " мс, get " + hashGet28 + " мс");
        System.out.println("TreeMap: put " + treePut28 + " мс, get " + treeGet28 + " мс");
        System.out.println("HashMap швидший на точковому пошуку, бо рахує бакет за хеш-кодом за O(1), а TreeMap спускається деревом за O(log n)");
        System.out.println("Зате TreeMap вже зберігає ключі відсортованими, тому діапазон дістається через subMap за O(log n) + кількість результатів, а для HashMap треба сортувати все за O(n log n)");

        System.out.println("\nЗавдання 29");
        System.out.println("listen / silent: " + areAnagrams("listen", "silent"));
        System.out.println("літо / тіло: " + areAnagrams("літо", "тіло"));
        System.out.println("hello / world: " + areAnagrams("hello", "world"));
        System.out.println("abc / abcd: " + areAnagrams("abc", "abcd"));

        System.out.println("\nЗавдання 30");
        int n30 = 35;
        long t30 = System.nanoTime();
        long resNaive30 = fibNaive(n30);
        double naiveTime30 = (System.nanoTime() - t30) / 1_000_000.0;
        Map<Integer, Long> cache30 = new HashMap<>();
        t30 = System.nanoTime();
        long resMemo30 = fibMemo(n30, cache30);
        double memoTime30 = (System.nanoTime() - t30) / 1_000_000.0;
        System.out.println("fibNaive(35) = " + resNaive30 + ", викликів: " + fibNaiveCalls + ", час: " + naiveTime30 + " мс");
        System.out.println("fibMemo(35) = " + resMemo30 + ", викликів: " + fibMemoCalls + ", час: " + memoTime30 + " мс");

        System.out.println("\nЗавдання 31");
        System.out.println("abacabad -> " + findFirstUniqueChar("abacabad"));
        System.out.println("swiss -> " + findFirstUniqueChar("swiss"));
        System.out.println("aabb -> " + findFirstUniqueChar("aabb"));

        System.out.println("\nЗавдання 32");
        Map<Integer, String> map32 = new HashMap<>();
        for (int i = 0; i < 50_000; i++) {
            map32.put(i, "VAL-" + i);
        }
        long t32 = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            map32.containsKey(49_000 + i);
        }
        double keyTime32 = (System.nanoTime() - t32) / 1_000_000.0;
        t32 = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            map32.containsValue("VAL-" + (49_000 + i));
        }
        double valueTime32 = (System.nanoTime() - t32) / 1_000_000.0;
        System.out.println("1000 викликів containsKey: " + keyTime32 + " мс");
        System.out.println("1000 викликів containsValue: " + valueTime32 + " мс");
        int[] sorted32 = new int[1_000_000];
        for (int i = 0; i < sorted32.length; i++) {
            sorted32[i] = i * 2;
        }
        int target32 = sorted32[999_999];
        int linearSteps32 = 0;
        for (int i = 0; i < sorted32.length; i++) {
            linearSteps32++;
            if (sorted32[i] == target32) {
                break;
            }
        }
        int binarySteps32 = 0;
        int low32 = 0;
        int high32 = sorted32.length - 1;
        while (low32 <= high32) {
            binarySteps32++;
            int mid32 = (low32 + high32) / 2;
            if (sorted32[mid32] == target32) {
                break;
            } else if (sorted32[mid32] < target32) {
                low32 = mid32 + 1;
            } else {
                high32 = mid32 - 1;
            }
        }
        System.out.println("Лінійний пошук: " + linearSteps32 + " ітерацій");
        System.out.println("Бінарний пошук: " + binarySteps32 + " ітерацій");
        System.out.println("Arrays.binarySearch знайшов індекс: " + Arrays.binarySearch(sorted32, target32));

        System.out.println("\nЗавдання 33");
        Map<Integer, String> docs33 = new LinkedHashMap<>();
        docs33.put(1, "Java це мова програмування");
        docs33.put(2, "Map це структура даних у Java");
        docs33.put(3, "HashMap швидкий пошук у Java");
        docs33.put(4, "TreeMap зберігає ключі відсортованими");
        Map<String, Set<Integer>> index33 = new HashMap<>();
        for (Map.Entry<Integer, String> doc : docs33.entrySet()) {
            for (String word : doc.getValue().toLowerCase().split(" ")) {
                index33.computeIfAbsent(word, w -> new TreeSet<>()).add(doc.getKey());
            }
        }
        System.out.println("java -> " + searchWord(index33, "java"));
        System.out.println("це -> " + searchWord(index33, "це"));
        System.out.println("TreeMap -> " + searchWord(index33, "TreeMap"));
        System.out.println("python -> " + searchWord(index33, "python"));

        System.out.println("\nЗавдання 34");
        SimpleLruCache<Integer, String> cache34 = new SimpleLruCache<>(3);
        cache34.put(1, "один");
        cache34.put(2, "два");
        cache34.put(3, "три");
        System.out.println("fetch(1): " + cache34.fetch(1));
        System.out.println("fetch(4): " + cache34.fetch(4));
        cache34.put(4, "чотири");
        System.out.println("fetch(2): " + cache34.fetch(2));
        System.out.println("fetch(3): " + cache34.fetch(3));
        System.out.println("fetch(1): " + cache34.fetch(1));
        System.out.println("fetch(4): " + cache34.fetch(4));
        System.out.println("Вміст кешу: " + cache34);
        System.out.println("Hits: " + cache34.getHits() + ", Misses: " + cache34.getMisses());
        System.out.printf("Cache Hit Rate: %.2f%%\n", cache34.getHitRate());

        System.out.println("\nЗавдання 35");
        EnumMap<Department, TreeMap<String, Double>> company35 = new EnumMap<>(Department.class);
        for (Department dep : Department.values()) {
            company35.put(dep, new TreeMap<>());
        }
        company35.get(Department.ENGINEERING).put("Шевченко", 65000.0);
        company35.get(Department.ENGINEERING).put("Бондаренко", 72000.0);
        company35.get(Department.ENGINEERING).put("Коваль", 58000.0);
        company35.get(Department.DESIGN).put("Мельник", 48000.0);
        company35.get(Department.DESIGN).put("Ткачук", 52000.0);
        company35.get(Department.MARKETING).put("Кравченко", 45000.0);
        company35.get(Department.MARKETING).put("Олійник", 41000.0);
        double budget35 = 0;
        for (Map.Entry<Department, TreeMap<String, Double>> entry : company35.entrySet()) {
            double depTotal = 0;
            System.out.println(entry.getKey() + ": " + entry.getValue());
            for (double salary : entry.getValue().values()) {
                depTotal += salary;
            }
            System.out.println("Фонд оплати праці " + entry.getKey() + ": " + depTotal);
            budget35 += depTotal;
        }
        System.out.println("Загальний бюджет компанії: " + budget35);

        System.out.println("\nЗавдання 36");
        LinkedHashMap<String, Integer> sessions36 = new LinkedHashMap<>();
        sessions36.put("token-A1", 5);
        sessions36.put("token-B2", 45);
        sessions36.put("token-C3", 12);
        sessions36.put("token-D4", 60);
        sessions36.put("token-E5", 31);
        sessions36.put("token-F6", 8);
        Map<String, Integer> sessionsCopy36 = new LinkedHashMap<>(sessions36);
        try {
            for (String token : sessionsCopy36.keySet()) {
                if (sessionsCopy36.get(token) > 30) {
                    sessionsCopy36.remove(token);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("remove всередині for-each -> ConcurrentModificationException");
        }
        System.out.println("Сесії до очищення: " + sessions36);
        Iterator<Map.Entry<String, Integer>> it36 = sessions36.entrySet().iterator();
        int removed36 = 0;
        while (it36.hasNext()) {
            Map.Entry<String, Integer> entry = it36.next();
            if (entry.getValue() > 30) {
                System.out.println("Видалено: " + entry.getKey() + " (" + entry.getValue() + " хв)");
                it36.remove();
                removed36++;
            }
        }
        System.out.println("Видалено сесій: " + removed36);
        System.out.println("Сесії після очищення: " + sessions36);

        System.out.println("\nЗавдання 37");
        String[] skus37 = {"SKU-001", "SKU-002", "SKU-003", "SKU-004", "SKU-005", "SKU-006"};
        double[] prices37 = {299.0, 799.0, 1250.0, 799.0, 1999.0, 450.0};
        HashMap<String, Double> productPrices37 = new HashMap<>();
        TreeMap<Double, List<String>> priceIndex37 = new TreeMap<>();
        for (int i = 0; i < skus37.length; i++) {
            productPrices37.put(skus37[i], prices37[i]);
            priceIndex37.computeIfAbsent(prices37[i], p -> new ArrayList<>()).add(skus37[i]);
        }
        System.out.println("Ціна SKU-003: " + productPrices37.get("SKU-003"));
        System.out.println("Ціна SKU-999: " + productPrices37.get("SKU-999"));
        System.out.println("Індекс цін: " + priceIndex37);
        System.out.println("Товари від 500.0 до 1500.0: " + priceIndex37.subMap(500.0, true, 1500.0, true));

        System.out.println("\nЗавдання 38");
        List<String> words38 = List.of("eat", "tea", "tan", "ate", "nat", "bat", "tab");
        Map<String, List<String>> anagrams38 = groupAnagrams(words38);
        for (Map.Entry<String, List<String>> entry : anagrams38.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println("Складність: O(n * k log k), де k - максимальна довжина слова");

        System.out.println("\nЗавдання 39");
        ConfigHub hub39 = new ConfigHub();
        hub39.setConfig(Environment.DEV, "db.url", "jdbc:mysql://localhost/dev_db");
        hub39.setConfig(Environment.DEV, "debug", "true");
        hub39.setConfig(Environment.STAGE, "db.url", "jdbc:mysql://stage-server/stage_db");
        hub39.setConfig(Environment.STAGE, "debug", "false");
        hub39.setConfig(Environment.PROD, "db.url", "jdbc:mysql://prod-server/prod_db");
        System.out.println("DEV db.url: " + hub39.getConfig(Environment.DEV, "db.url", "немає"));
        System.out.println("STAGE db.url: " + hub39.getConfig(Environment.STAGE, "db.url", "немає"));
        System.out.println("PROD db.url: " + hub39.getConfig(Environment.PROD, "db.url", "немає"));
        System.out.println("PROD debug: " + hub39.getConfig(Environment.PROD, "debug", "false (за замовчуванням)"));
        System.out.println("DEV і PROD мають різні db.url: " + !hub39.getConfig(Environment.DEV, "db.url", "").equals(hub39.getConfig(Environment.PROD, "db.url", "")));
        Properties devProps39 = hub39.exportAsProperties(Environment.DEV);
        devProps39.setProperty("debug", "змінено в копії");
        System.out.println("Properties DEV: " + devProps39);
        System.out.println("debug у DEV після зміни копії: " + hub39.getConfig(Environment.DEV, "debug", ""));
        try {
            hub39.setConfig(Environment.DEV, null, "value");
        } catch (IllegalArgumentException e) {
            System.out.println("setConfig з null -> IllegalArgumentException");
        }
    }

    enum OrderStatus { NEW, PROCESSING, SHIPPED, DELIVERED, CANCELLED }

    enum Department { ENGINEERING, DESIGN, MARKETING }

    enum Environment { DEV, STAGE, PROD }

    static void updateStatusStats(EnumMap<OrderStatus, Integer> stats, OrderStatus[] orders) {
        for (OrderStatus status : orders) {
            stats.put(status, stats.get(status) + 1);
        }
    }

    static <K> String tryPut(Map<K, String> map, K key, String value) {
        try {
            map.put(key, value);
            return "дозволено";
        } catch (NullPointerException e) {
            return "NullPointerException";
        }
    }

    static void testNullSupport() {
        Map<String, String> hashMap = new HashMap<>();
        Map<String, String> treeMap = new TreeMap<>();
        Map<OrderStatus, String> enumMap = new EnumMap<>(OrderStatus.class);
        Map<String, String> concurrentMap = new ConcurrentHashMap<>();
        System.out.println("HashMap:           null-ключ: " + tryPut(hashMap, null, "x") + ", null-значення: " + tryPut(hashMap, "key", null));
        System.out.println("TreeMap:           null-ключ: " + tryPut(treeMap, null, "x") + ", null-значення: " + tryPut(treeMap, "key", null));
        System.out.println("EnumMap:           null-ключ: " + tryPut(enumMap, null, "x") + ", null-значення: " + tryPut(enumMap, OrderStatus.NEW, null));
        System.out.println("ConcurrentHashMap: null-ключ: " + tryPut(concurrentMap, null, "x") + ", null-значення: " + tryPut(concurrentMap, "key", null));
    }

    static class MutableKey {
        private String code;

        MutableKey(String code) {
            this.code = code;
        }

        void setCode(String code) {
            this.code = code;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            MutableKey other = (MutableKey) o;
            return Objects.equals(code, other.code);
        }

        @Override
        public int hashCode() {
            return Objects.hash(code);
        }
    }

    static final class ImmutableKey {
        private final String code;

        ImmutableKey(String code) {
            this.code = code;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            ImmutableKey other = (ImmutableKey) o;
            return Objects.equals(code, other.code);
        }

        @Override
        public int hashCode() {
            return Objects.hash(code);
        }
    }

    static class Repository<K, V> {
        private final Map<K, V> storage = new LinkedHashMap<>();

        public void save(K id, V entity) {
            if (id != null && entity != null) {
                storage.put(id, entity);
            } else {
                throw new IllegalArgumentException("id та entity не можуть бути null");
            }
        }

        public V findById(K id) {
            return storage.get(id);
        }

        public boolean deleteById(K id) {
            return storage.remove(id) != null;
        }

        public Map<K, V> findAllSnapshot() {
            return new LinkedHashMap<>(storage);
        }
    }

    public static <K, V> Map<V, List<K>> invertMap(Map<K, V> source) {
        Map<V, List<K>> result = new LinkedHashMap<>();
        for (Map.Entry<K, V> entry : source.entrySet()) {
            result.computeIfAbsent(entry.getValue(), v -> new ArrayList<>()).add(entry.getKey());
        }
        return result;
    }

    public static <K extends Comparable<K>, V> TreeMap<K, V> sortByKey(Map<K, V> input) {
        return new TreeMap<>(input);
    }

    public static <K extends Comparable<K>, V> K findMaxKey(Map<K, V> map) {
        K max = null;
        for (K key : map.keySet()) {
            if (max == null || key.compareTo(max) > 0) {
                max = key;
            }
        }
        return max;
    }

    public static <K, V extends Number> double sumValues(Map<K, V> map) {
        double sum = 0;
        for (V value : map.values()) {
            sum += value.doubleValue();
        }
        return sum;
    }

    public static <K, V extends Number> K findKeyWithMaxValue(Map<K, V> map) {
        K maxKey = null;
        double maxValue = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (maxKey == null || entry.getValue().doubleValue() > maxValue) {
                maxKey = entry.getKey();
                maxValue = entry.getValue().doubleValue();
            }
        }
        return maxKey;
    }

    static class FrequencyCounter<T> {
        private final Map<T, Integer> counts = new HashMap<>();

        public void record(T item) {
            counts.merge(item, 1, Integer::sum);
        }

        public int getCount(T item) {
            return counts.getOrDefault(item, 0);
        }

        public T getMostFrequent() {
            T best = null;
            int bestCount = 0;
            for (Map.Entry<T, Integer> entry : counts.entrySet()) {
                if (entry.getValue() > bestCount) {
                    best = entry.getKey();
                    bestCount = entry.getValue();
                }
            }
            return best;
        }

        public static <T extends Comparable<T>> TreeMap<T, Integer> toSortedMap(FrequencyCounter<T> counter) {
            return new TreeMap<>(counter.counts);
        }
    }

    public static void printNumericMap(Map<?, ? extends Number> map) {
        for (Map.Entry<?, ? extends Number> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static <K, V> void copyEntries(Map<? extends K, ? extends V> source, Map<? super K, ? super V> target) {
        for (Map.Entry<? extends K, ? extends V> entry : source.entrySet()) {
            target.put(entry.getKey(), entry.getValue());
        }
    }

    public static <K, V> Map<K, V> mergeMaps(Map<K, V> first, Map<K, V> second, BinaryOperator<V> resolver) {
        Map<K, V> result = new LinkedHashMap<>(first);
        for (Map.Entry<K, V> entry : second.entrySet()) {
            result.merge(entry.getKey(), entry.getValue(), resolver);
        }
        return result;
    }

    public static <K, V> Map<K, V> filterMap(Map<K, V> source, Predicate<Map.Entry<K, V>> condition) {
        Map<K, V> result = new LinkedHashMap<>();
        for (Map.Entry<K, V> entry : source.entrySet()) {
            if (condition.test(entry)) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }

    public static int[] twoSumNaive(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                naiveOps++;
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    public static int[] twoSumFast(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            fastOps++;
            if (seen.containsKey(need)) {
                return new int[]{seen.get(need), i};
            }
            seen.put(nums[i], i);
            fastOps++;
        }
        return null;
    }

    public static boolean areAnagrams(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        Map<Character, Integer> counts = new HashMap<>();
        for (char c : a.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }
        for (char c : b.toCharArray()) {
            counts.merge(c, -1, Integer::sum);
        }
        for (int value : counts.values()) {
            if (value != 0) {
                return false;
            }
        }
        return true;
    }

    public static long fibNaive(int n) {
        fibNaiveCalls++;
        if (n <= 1) {
            return n;
        }
        return fibNaive(n - 1) + fibNaive(n - 2);
    }

    public static long fibMemo(int n, Map<Integer, Long> cache) {
        fibMemoCalls++;
        if (n <= 1) {
            return n;
        }
        if (cache.containsKey(n)) {
            return cache.get(n);
        }
        long result = fibMemo(n - 1, cache) + fibMemo(n - 2, cache);
        cache.put(n, result);
        return result;
    }

    public static Character findFirstUniqueChar(String text) {
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char c : text.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return null;
    }

    public static Set<Integer> searchWord(Map<String, Set<Integer>> index, String word) {
        return index.getOrDefault(word.toLowerCase(), new TreeSet<>());
    }

    static class SimpleLruCache<K, V> extends LinkedHashMap<K, V> {
        private final int maxCapacity;
        private int hits = 0;
        private int misses = 0;

        public SimpleLruCache(int maxCapacity) {
            super(maxCapacity, 0.75f, true);
            this.maxCapacity = maxCapacity;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > maxCapacity;
        }

        public V fetch(K key) {
            V value = get(key);
            if (value != null) {
                hits++;
            } else {
                misses++;
            }
            return value;
        }

        public int getHits() {
            return hits;
        }

        public int getMisses() {
            return misses;
        }

        public double getHitRate() {
            if (hits + misses == 0) {
                return 0.0;
            }
            return hits * 100.0 / (hits + misses);
        }
    }

    public static Map<String, List<String>> groupAnagrams(List<String> words) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        return groups;
    }

    static class ConfigHub {
        private final EnumMap<Environment, ConcurrentHashMap<String, String>> configs = new EnumMap<>(Environment.class);

        ConfigHub() {
            for (Environment env : Environment.values()) {
                configs.put(env, new ConcurrentHashMap<>());
            }
        }

        public void setConfig(Environment env, String key, String value) {
            if (env == null || key == null || value == null) {
                throw new IllegalArgumentException("env, key та value не можуть бути null");
            }
            configs.get(env).put(key, value);
        }

        public String getConfig(Environment env, String key, String fallback) {
            return configs.get(env).getOrDefault(key, fallback);
        }

        public Properties exportAsProperties(Environment env) {
            Properties props = new Properties();
            for (Map.Entry<String, String> entry : configs.get(env).entrySet()) {
                props.setProperty(entry.getKey(), entry.getValue());
            }
            return props;
        }
    }
}