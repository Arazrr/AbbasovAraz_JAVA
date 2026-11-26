package semester1.Practice_12_Abbasov_Araz;

import java.util.*;

public class Practice12_Main {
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
        task31();
        task32();
        task33();
        task34();
        task35();
        task36();
        task37();
        task38();
        task39();
    }

    public static void task1() {
        System.out.println("========= Завдання 1 ==========");
        Set<String> langs = new HashSet<>();
        System.out.println(langs.add("Java"));
        System.out.println(langs.add("Python"));
        System.out.println(langs.add("C++"));
        System.out.println(langs.add("Java"));
        System.out.println(langs.add("Kotlin"));
        System.out.println(langs.add("Python"));
        System.out.println("Розмір: " + langs.size());
        System.out.println("Є Java: " + langs.contains("Java"));
        System.out.println("Є Rust: " + langs.contains("Rust"));
        langs.remove("C++");
        System.out.println("Після видалення: " + langs);
    }

    public static void task2() {
        System.out.println("========= Завдання 2 ==========");
        String[] cities = {"Львів", "Київ", "Одеса", "Дніпро", "Харків", "Київ", "Львів", "Чернівці"};
        HashSet<String> hashSet = new HashSet<>();
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        TreeSet<String> treeSet = new TreeSet<>();
        for (String city : cities) {
            hashSet.add(city);
            linkedHashSet.add(city);
            treeSet.add(city);
        }
        System.out.println("HashSet: " + hashSet);
        System.out.println("LinkedHashSet: " + linkedHashSet);
        System.out.println("TreeSet: " + treeSet);
    }

    public static List<String> deduplicatePreserveOrder(List<String> input) {
        return new ArrayList<>(new LinkedHashSet<>(input));
    }

    public static void task3() {
        System.out.println("========= Завдання 3 ==========");
        List<String> rawLogs = new ArrayList<>(List.of(
                "192.168.1.10", "192.168.1.11", "192.168.1.10", "10.0.0.1",
                "192.168.1.12", "192.168.1.11", "172.16.0.1", "10.0.0.2",
                "192.168.1.10", "172.16.0.1", "10.0.0.3", "192.168.1.12"
        ));
        List<String> uniqueLogs = deduplicatePreserveOrder(rawLogs);
        System.out.println("До: " + rawLogs.size());
        System.out.println("Після: " + uniqueLogs.size());
        System.out.println("Відкинуто дублікатів: " + (rawLogs.size() - uniqueLogs.size()));
        System.out.println(uniqueLogs);
    }

    public static String findFirstDuplicate(List<String> ids) {
        Set<String> seen = new HashSet<>();
        for (String id : ids) {
            if (!seen.add(id)) {
                return id;
            }
        }
        return null;
    }

    public static void task4() {
        System.out.println("========= Завдання 4 ==========");
        List<String> receiptIds = List.of("R100", "R101", "R102", "R101", "R103");
        List<String> uniqueIds = List.of("R200", "R201", "R202");
        System.out.println("Перший дублікат: " + findFirstDuplicate(receiptIds));
        System.out.println("Унікальний список: " + findFirstDuplicate(uniqueIds));
    }

    public static void task5() {
        System.out.println("========= Завдання 5 ==========");
        String text = "Java is fast, Java is safe! Collections: List, Set, and Iterator.";
        String normalized = text.toLowerCase().replaceAll("[^\\p{L}\\p{N}\\s]", " ").trim();
        String[] words = normalized.split("\\s+");
        TreeSet<String> uniqueWords = new TreeSet<>(Arrays.asList(words));
        double diversity = (double) uniqueWords.size() / words.length * 100;
        System.out.println("Загальна кількість слів: " + words.length);
        System.out.println("Унікальних слів: " + uniqueWords.size());
        System.out.println("Перше слово: " + uniqueWords.first());
        System.out.println("Останнє слово: " + uniqueWords.last());
        System.out.println("Лексичне різноманіття: " + diversity + "%");
    }

    public static boolean registerPromoCode(Set<String> activeCodes, String code) {
        if (code == null || code.trim().isEmpty()) {
            return false;
        }
        return activeCodes.add(code.trim().toUpperCase());
    }

    public static void task6() {
        System.out.println("========= Завдання 6 ==========");
        Set<String> hashSet = new HashSet<>();
        Set<String> linkedHashSet = new LinkedHashSet<>();
        System.out.println("HashSet null: " + hashSet.add(null) + ", повторно: " + hashSet.add(null));
        System.out.println("LinkedHashSet null: " + linkedHashSet.add(null) + ", повторно: " + linkedHashSet.add(null));
        try {
            Set<String> treeSet = new TreeSet<>();
            treeSet.add(null);
        } catch (NullPointerException e) {
            System.out.println("TreeSet не приймає null");
        }
        Set<String> activeCodes = new HashSet<>();
        System.out.println(registerPromoCode(activeCodes, "spring10"));
        System.out.println(registerPromoCode(activeCodes, "SPRING10"));
        System.out.println(registerPromoCode(activeCodes, ""));
        System.out.println(registerPromoCode(activeCodes, null));
        System.out.println(activeCodes);
    }

    public static void task7() {
        System.out.println("========= Завдання 7 ==========");
        TreeSet<Double> temperatures = new TreeSet<>(List.of(
                -4.5, 0.0, 12.3, 18.7, 22.1, 25.0, 31.4, 36.6, 40.2, 15.5
        ));
        System.out.println("Мінімум: " + temperatures.first());
        System.out.println("Максимум: " + temperatures.last());
        System.out.println("Нижче 20: " + temperatures.headSet(20.0));
        System.out.println("Комфортний діапазон: " + temperatures.subSet(15.0, 32.0));
        System.out.println("Стеля 20: " + temperatures.ceiling(20.0));
        System.out.println("Підлога 20: " + temperatures.floor(20.0));
    }

    public static void task8() {
        System.out.println("========= Завдання 8 ==========");
        List<Integer> arrayList = new ArrayList<>(100_000);
        Set<Integer> hashSet = new HashSet<>();
        for (int i = 0; i < 100_000; i++) {
            arrayList.add(i);
            hashSet.add(i);
        }
        long start = System.nanoTime();
        int listFound = 0;
        for (int i = 90_000; i < 100_000; i++) {
            if (arrayList.contains(i)) listFound++;
        }
        for (int i = 100_000; i < 110_000; i++) {
            if (arrayList.contains(i)) listFound++;
        }
        long listTime = System.nanoTime() - start;

        start = System.nanoTime();
        int setFound = 0;
        for (int i = 90_000; i < 100_000; i++) {
            if (hashSet.contains(i)) setFound++;
        }
        for (int i = 100_000; i < 110_000; i++) {
            if (hashSet.contains(i)) setFound++;
        }
        long setTime = System.nanoTime() - start;

        double listMs = listTime / 1_000_000.0;
        double setMs = setTime / 1_000_000.0;
        System.out.println("ArrayList: " + listMs + " мс, знайдено: " + listFound);
        System.out.println("HashSet: " + setMs + " мс, знайдено: " + setFound);
        System.out.println("HashSet швидший у " + (setTime == 0 ? 0 : (double) listTime / setTime) + " разів");
    }

    public static class SetMathUtils {
        public static <T> Set<T> union(Set<T> a, Set<T> b) {
            Set<T> result = new HashSet<>(a);
            result.addAll(b);
            return result;
        }

        public static <T> Set<T> intersection(Set<T> a, Set<T> b) {
            Set<T> result = new HashSet<>(a);
            result.retainAll(b);
            return result;
        }

        public static <T> Set<T> difference(Set<T> a, Set<T> b) {
            Set<T> result = new HashSet<>(a);
            result.removeAll(b);
            return result;
        }

        public static <T> Set<T> symmetricDifference(Set<T> a, Set<T> b) {
            Set<T> result = union(a, b);
            result.removeAll(intersection(a, b));
            return result;
        }
    }

    public static void task9() {
        System.out.println("========= Завдання 9 ==========");
        Set<Integer> a = new HashSet<>(List.of(1, 2, 3, 4, 5));
        Set<Integer> b = new HashSet<>(List.of(4, 5, 6, 7, 8));
        System.out.println("Об'єднання: " + SetMathUtils.union(a, b));
        System.out.println("Перетин: " + SetMathUtils.intersection(a, b));
        System.out.println("Різниця: " + SetMathUtils.difference(a, b));
        System.out.println("Симетрична різниця: " + SetMathUtils.symmetricDifference(a, b));
        System.out.println("Початкова A: " + a);
        System.out.println("Початкова B: " + b);
    }

    public static double jaccard(Set<String> a, Set<String> b) {
        if (a.isEmpty() && b.isEmpty()) return 1.0;
        Set<String> intersection = SetMathUtils.intersection(a, b);
        Set<String> union = SetMathUtils.union(a, b);
        return (double) intersection.size() / union.size();
    }

    public static void task10() {
        System.out.println("========= Завдання 10 ==========");
        Set<String> vacancy = new HashSet<>(List.of("Java", "SQL", "Git", "Docker", "Spring"));
        Map<String, Set<String>> candidates = new LinkedHashMap<>();
        candidates.put("Кандидат 1", new HashSet<>(List.of("Java", "SQL", "Git", "Python")));
        candidates.put("Кандидат 2", new HashSet<>(List.of("Java", "Docker", "Spring")));
        candidates.put("Кандидат 3", new HashSet<>(List.of("Python", "SQL", "Git")));
        for (Map.Entry<String, Set<String>> entry : candidates.entrySet()) {
            Set<String> missing = SetMathUtils.difference(vacancy, entry.getValue());
            System.out.println(entry.getKey() + ": " + jaccard(vacancy, entry.getValue()) * 100 + "%");
            System.out.println("Не вистачає: " + missing);
        }
    }

    public static boolean hasAccess(Set<String> userPerms, Set<String> requiredPerms) {
        return userPerms.containsAll(requiredPerms);
    }

    public static Set<String> getMissingPermissions(Set<String> userPerms, Set<String> requiredPerms) {
        return SetMathUtils.difference(requiredPerms, userPerms);
    }

    public static void task11() {
        System.out.println("========= Завдання 11 ==========");
        Set<String> userPermissions = new HashSet<>(List.of("READ", "WRITE", "EXPORT"));
        Set<String> full = new HashSet<>(List.of("READ", "WRITE"));
        Set<String> partial = new HashSet<>(List.of("READ", "DELETE"));
        Set<String> empty = new HashSet<>();
        System.out.println("Повний доступ: " + hasAccess(userPermissions, full));
        System.out.println("Нестача прав: " + getMissingPermissions(userPermissions, partial));
        System.out.println("Порожні вимоги: " + hasAccess(userPermissions, empty));
    }

    public static class BrokenPoint2D {
        private final int x;
        private final int y;

        public BrokenPoint2D(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static class ValidPoint2D {
        private final int x;
        private final int y;

        public ValidPoint2D(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ValidPoint2D other)) return false;
            return x == other.x && y == other.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }

        @Override
        public String toString() {
            return "(" + x + "; " + y + ")";
        }
    }

    public static void task12() {
        System.out.println("========= Завдання 12 ==========");
        int[][] points = {{0, 0}, {3, 4}, {0, 0}, {3, 4}};
        Set<BrokenPoint2D> broken = new HashSet<>();
        Set<ValidPoint2D> valid = new HashSet<>();
        for (int[] point : points) {
            broken.add(new BrokenPoint2D(point[0], point[1]));
            valid.add(new ValidPoint2D(point[0], point[1]));
        }
        System.out.println("BrokenPoint2D: " + broken.size());
        System.out.println("ValidPoint2D: " + valid.size());
        System.out.println("Є точка (3, 4): " + valid.contains(new ValidPoint2D(3, 4)));
    }

    public static class StudentRecord {
        private final String studentId;
        private String fullName;
        private double gpa;

        public StudentRecord(String studentId, String fullName, double gpa) {
            this.studentId = studentId;
            this.fullName = fullName;
            this.gpa = gpa;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof StudentRecord other)) return false;
            return Objects.equals(studentId, other.studentId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(studentId);
        }

        @Override
        public String toString() {
            return studentId + " " + fullName + " " + gpa;
        }
    }

    public static void task13() {
        System.out.println("========= Завдання 13 ==========");
        Set<StudentRecord> records = new HashSet<>();
        records.add(new StudentRecord("S001", "Іван Петренко", 90.5));
        records.add(new StudentRecord("S002", "Олена Коваль", 95.0));
        records.add(new StudentRecord("S003", "Андрій Мельник", 82.0));
        records.add(new StudentRecord("S004", "Марія Шевченко", 88.0));
        records.add(new StudentRecord("S001", "Іван Петренко", 99.0));
        System.out.println("Кількість записів: " + records.size());
        System.out.println(records);
    }

    public static class MutableTag {
        private String label;

        public MutableTag(String label) {
            this.label = label;
        }

        public void setLabel(String label) {
            this.label = label;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof MutableTag other)) return false;
            return Objects.equals(label, other.label);
        }

        @Override
        public int hashCode() {
            return Objects.hash(label);
        }

        @Override
        public String toString() {
            return label;
        }
    }

    public static void task14() {
        System.out.println("========= Завдання 14 ==========");
        Set<MutableTag> set = new HashSet<>();
        MutableTag tag = new MutableTag("java");
        set.add(tag);
        System.out.println("До зміни: " + set.contains(tag));
        tag.setLabel("kotlin");
        System.out.println("Після зміни contains: " + set.contains(tag));
        System.out.println("Після зміни remove: " + set.remove(tag));
        System.out.println("Розмір: " + set.size());

        MutableTag safeTag = new MutableTag("java");
        Set<MutableTag> safeSet = new HashSet<>();
        safeSet.add(safeTag);
        safeSet.remove(safeTag);
        safeTag.setLabel("kotlin");
        safeSet.add(safeTag);
        System.out.println("Безпечне оновлення: " + safeSet);
    }

    public static class ServerNode implements Comparable<ServerNode> {
        private final String hostName;
        private final int pingMs;
        private final double cpuLoad;

        public ServerNode(String hostName, int pingMs, double cpuLoad) {
            this.hostName = hostName;
            this.pingMs = pingMs;
            this.cpuLoad = cpuLoad;
        }

        @Override
        public int compareTo(ServerNode other) {
            int result = Integer.compare(pingMs, other.pingMs);
            return result != 0 ? result : hostName.compareTo(other.hostName);
        }

        @Override
        public String toString() {
            return hostName + " ping=" + pingMs + "ms cpu=" + cpuLoad + "%";
        }
    }

    public static void task15() {
        System.out.println("========= Завдання 15 ==========");
        TreeSet<ServerNode> byPing = new TreeSet<>();
        byPing.add(new ServerNode("server-c", 35, 40.0));
        byPing.add(new ServerNode("server-a", 12, 65.0));
        byPing.add(new ServerNode("server-b", 12, 30.0));
        byPing.add(new ServerNode("server-d", 80, 20.0));
        TreeSet<ServerNode> byCpu = new TreeSet<>(
                Comparator.comparingDouble((ServerNode s) -> s.cpuLoad).reversed()
                        .thenComparing(s -> s.hostName)
        );
        byCpu.addAll(byPing);
        System.out.println("За ping: " + byPing);
        System.out.println("За cpu: " + byCpu);
    }

    public static final class IntVector2D {
        private final int dx;
        private final int dy;

        public IntVector2D(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        public int dotProduct(IntVector2D other) {
            return dx * other.dx + dy * other.dy;
        }

        public double norm() {
            return Math.sqrt(dx * dx + dy * dy);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof IntVector2D other)) return false;
            return dx == other.dx && dy == other.dy;
        }

        @Override
        public int hashCode() {
            return Objects.hash(dx, dy);
        }

        @Override
        public String toString() {
            return "(" + dx + ", " + dy + ")";
        }
    }

    public static void task16() {
        System.out.println("========= Завдання 16 ==========");
        IntVector2D[] vectors = {
                new IntVector2D(1, 0), new IntVector2D(0, 1),
                new IntVector2D(1, 1), new IntVector2D(-1, 1),
                new IntVector2D(1, 0), new IntVector2D(0, 0)
        };
        Set<IntVector2D> unique = new LinkedHashSet<>(Arrays.asList(vectors));
        System.out.println("Унікальні вектори: " + unique);
        List<IntVector2D> list = new ArrayList<>(unique);
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                IntVector2D a = list.get(i);
                IntVector2D b = list.get(j);
                if (a.norm() != 0 && b.norm() != 0 && a.dotProduct(b) == 0) {
                    System.out.println(a + " та " + b);
                }
            }
        }
    }

    public static <T> void printViaIterator(Iterable<T> collection, String title) {
        System.out.println(title);
        Iterator<T> it = collection.iterator();
        int index = 1;
        while (it.hasNext()) {
            System.out.println(index++ + ". " + it.next());
        }
    }

    public static void task17() {
        System.out.println("========= Завдання 17 ==========");
        List<String> planetsList = new ArrayList<>(List.of(
                "Меркурій", "Венера", "Земля", "Марс", "Юпітер", "Сатурн", "Уран", "Нептун"
        ));
        Set<String> planetsSet = new HashSet<>(planetsList);
        printViaIterator(planetsList, "ArrayList:");
        printViaIterator(planetsSet, "HashSet:");
        printViaIterator(new LinkedHashSet<>(planetsList), "LinkedHashSet:");
        printViaIterator(new TreeSet<>(planetsList), "TreeSet:");
    }

    public static void task18() {
        System.out.println("========= Завдання 18 ==========");
        List<Integer> numbers = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        try {
            for (Integer n : numbers) {
                if (n % 2 != 0) {
                    numbers.remove(n);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Виявлено ConcurrentModificationException");
        }
        List<Integer> safeNumbers = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        Iterator<Integer> it = safeNumbers.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 != 0) {
                it.remove();
            }
        }
        System.out.println("Після безпечного видалення: " + safeNumbers);
    }

    public static class UserSession {
        private final String token;
        private final int idleMinutes;

        public UserSession(String token, int idleMinutes) {
            this.token = token;
            this.idleMinutes = idleMinutes;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof UserSession other)) return false;
            return Objects.equals(token, other.token);
        }

        @Override
        public int hashCode() {
            return Objects.hash(token);
        }

        @Override
        public String toString() {
            return token + "(" + idleMinutes + " хв)";
        }
    }

    public static int purgeExpiredSessions(Set<UserSession> sessions, int maxIdleMinutes) {
        int removed = 0;
        Iterator<UserSession> it = sessions.iterator();
        while (it.hasNext()) {
            if (it.next().idleMinutes > maxIdleMinutes) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public static void task19() {
        System.out.println("========= Завдання 19 ==========");
        Set<UserSession> activeSessions = new LinkedHashSet<>();
        activeSessions.add(new UserSession("T1", 2));
        activeSessions.add(new UserSession("T2", 15));
        activeSessions.add(new UserSession("T3", 30));
        activeSessions.add(new UserSession("T4", 45));
        activeSessions.add(new UserSession("T5", 60));
        activeSessions.add(new UserSession("T6", 90));
        activeSessions.add(new UserSession("T7", 120));
        System.out.println("Видалено: " + purgeExpiredSessions(activeSessions, 30));
        System.out.println(activeSessions);
    }

    public static void task20() {
        System.out.println("========= Завдання 20 ==========");
        List<String> stations = new ArrayList<>(List.of(
                "Вокзальна", "Університет", "Театральна", "Хрещатик", "Арсенальна"
        ));
        ListIterator<String> lit = stations.listIterator();
        while (lit.hasNext()) {
            String station = lit.next();
            System.out.println(lit.previousIndex() + ": " + station);
        }
        System.out.println("Зворотний маршрут:");
        while (lit.hasPrevious()) {
            System.out.println(lit.previous());
        }
    }

    public static void task21() {
        System.out.println("========= Завдання 21 ==========");
        List<String> commands = new ArrayList<>(List.of("START", "LOAD", "ERROR_TEMP", "PROCESS", "STOP"));
        ListIterator<String> lit = commands.listIterator();
        while (lit.hasNext()) {
            String command = lit.next();
            if (command.equals("ERROR_TEMP")) {
                lit.set("RETRY");
            }
            if (command.equals("LOAD")) {
                lit.add("VALIDATE");
            }
        }
        System.out.println(commands);
    }

    public static int cleanWithIterator(List<Double> data) {
        int removed = 0;
        Iterator<Double> it = data.iterator();
        while (it.hasNext()) {
            Double value = it.next();
            if (value == null || Double.isNaN(value) || value < 0 || value > 100.0) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public static int cleanWithRemoveIf(List<Double> data) {
        int before = data.size();
        data.removeIf(v -> v == null || Double.isNaN(v) || v < 0 || v > 100.0);
        return before - data.size();
    }

    public static double average(List<Double> values) {
        double sum = 0;
        for (double value : values) sum += value;
        return values.isEmpty() ? 0 : sum / values.size();
    }

    public static void task22() {
        System.out.println("========= Завдання 22 ==========");
        List<Double> readings1 = new ArrayList<>(Arrays.asList(
                20.5, 21.0, Double.NaN, -4.0, 99.2, 101.0, 18.4, 22.7, 0.0, 45.5, 70.0, 12.3
        ));
        List<Double> readings2 = new ArrayList<>(readings1);
        System.out.println("Видалено Iterator: " + cleanWithIterator(readings1));
        System.out.println("Видалено removeIf: " + cleanWithRemoveIf(readings2));
        System.out.println("Iterator: " + readings1);
        System.out.println("removeIf: " + readings2);
        System.out.println("Середнє: " + average(readings1));
    }

    public static int removeDuplicatesInPlace(List<String> list) {
        Set<String> seen = new HashSet<>();
        Iterator<String> it = list.iterator();
        int removed = 0;
        while (it.hasNext()) {
            if (!seen.add(it.next())) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public static void task23() {
        System.out.println("========= Завдання 23 ==========");
        List<String> tags = new ArrayList<>(List.of("oop", "java", "set", "java", "iterator", "oop", "list", "set"));
        System.out.println("Видалено дублікатів: " + removeDuplicatesInPlace(tags));
        System.out.println(tags);
    }

    public static void task24() {
        System.out.println("========= Завдання 24 ==========");
        List<Integer> a = List.of(1, 4, 7, 12, 20);
        List<Integer> b = List.of(2, 4, 9, 12, 15, 25);
        Iterator<Integer> ia = a.iterator();
        Iterator<Integer> ib = b.iterator();
        Integer va = ia.hasNext() ? ia.next() : null;
        Integer vb = ib.hasNext() ? ib.next() : null;
        List<Integer> merged = new ArrayList<>();
        while (va != null || vb != null) {
            int next;
            if (vb == null || (va != null && va <= vb)) {
                next = va;
                va = ia.hasNext() ? ia.next() : null;
            } else {
                next = vb;
                vb = ib.hasNext() ? ib.next() : null;
            }
            if (merged.isEmpty() || merged.get(merged.size() - 1) != next) {
                merged.add(next);
            }
        }
        System.out.println(merged);
    }

    public static class ArithmeticProgression implements Iterable<Double> {
        private final double first;
        private final double step;
        private final int count;

        public ArithmeticProgression(double first, double step, int count) {
            if (count < 0) throw new IllegalArgumentException("count має бути >= 0");
            this.first = first;
            this.step = step;
            this.count = count;
        }

        @Override
        public Iterator<Double> iterator() {
            return new Iterator<>() {
                private int index;

                @Override
                public boolean hasNext() {
                    return index < count;
                }

                @Override
                public Double next() {
                    if (!hasNext()) throw new NoSuchElementException();
                    return first + index++ * step;
                }
            };
        }
    }

    public static void task25() {
        System.out.println("========= Завдання 25 ==========");
        ArithmeticProgression progression = new ArithmeticProgression(2.0, 3.0, 6);
        double sum = 0;
        for (double value : progression) {
            System.out.print(value + " ");
            sum += value;
        }
        double formula = 6 * (2 * 2.0 + (6 - 1) * 3.0) / 2;
        System.out.println();
        System.out.println("Сума через for-each: " + sum);
        System.out.println("Сума за формулою: " + formula);
    }

    public static final class Song {
        private final String title;
        private final String artist;
        private final int durationSec;

        public Song(String title, String artist, int durationSec) {
            this.title = title;
            this.artist = artist;
            this.durationSec = durationSec;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Song other)) return false;
            return Objects.equals(title, other.title) && Objects.equals(artist, other.artist);
        }

        @Override
        public int hashCode() {
            return Objects.hash(title, artist);
        }

        @Override
        public String toString() {
            return title + " — " + artist;
        }
    }

    public static class Playlist implements Iterable<Song> {
        private final Set<Song> tracks = new LinkedHashSet<>();

        public void addSong(Song song) {
            tracks.add(song);
        }

        public Set<Song> getTracksCopy() {
            return new LinkedHashSet<>(tracks);
        }

        @Override
        public Iterator<Song> iterator() {
            return Collections.unmodifiableSet(tracks).iterator();
        }
    }

    public static void task26() {
        System.out.println("========= Завдання 26 ==========");
        Playlist playlist = new Playlist();
        playlist.addSong(new Song("Song A", "Artist A", 180));
        playlist.addSong(new Song("Song B", "Artist B", 210));
        playlist.addSong(new Song("Song A", "Artist A", 180));
        int totalDuration = 0;
        for (Song song : playlist) {
            System.out.println(song);
            totalDuration += song.durationSec;
        }
        System.out.println("Тривалість: " + totalDuration + " сек");
        System.out.println("Копія треків: " + playlist.getTracksCopy());
    }

    public interface Scalable {
        void scale(double factor);
    }

    public static abstract class AbstractShape {
        protected String name;

        public AbstractShape(String name) {
            this.name = name;
        }

        public abstract double area();
    }

    public static class Circle extends AbstractShape implements Scalable {
        private double radius;

        public Circle(String name, double radius) {
            super(name);
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }

        @Override
        public void scale(double factor) {
            radius *= factor;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public static class Rectangle extends AbstractShape implements Scalable {
        private double width;
        private double height;

        public Rectangle(String name, double width, double height) {
            super(name);
            this.width = width;
            this.height = height;
        }

        @Override
        public double area() {
            return width * height;
        }

        @Override
        public void scale(double factor) {
            width *= factor;
            height *= factor;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public static final class FixedStampSquare extends AbstractShape {
        private final double side;

        public FixedStampSquare(String name, double side) {
            super(name);
            this.side = side;
        }

        @Override
        public double area() {
            return side * side;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public static void task27() {
        System.out.println("========= Завдання 27 ==========");
        List<AbstractShape> shapes = new ArrayList<>(List.of(
                new Circle("Circle 1", 1.0),
                new Circle("Circle 2", 3.0),
                new Rectangle("Rectangle 1", 2.0, 3.0),
                new Rectangle("Rectangle 2", 5.0, 4.0),
                new FixedStampSquare("Square 1", 2.0),
                new FixedStampSquare("Square 2", 5.0)
        ));
        Iterator<AbstractShape> it = shapes.iterator();
        while (it.hasNext()) {
            if (it.next().area() < 15.0) it.remove();
        }
        for (AbstractShape shape : shapes) {
            if (shape instanceof Scalable sc) sc.scale(1.5);
            System.out.println(shape + ": " + shape.area());
        }
    }

    public static abstract class FinancialAsset {
        private final String ticker;
        protected double investedAmount;

        public FinancialAsset(String ticker, double investedAmount) {
            this.ticker = ticker;
            this.investedAmount = investedAmount;
        }

        public abstract double annualYieldPercent();

        public final double calculateAnnualProfit() {
            return investedAmount * annualYieldPercent() / 100.0;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof FinancialAsset other)) return false;
            return Objects.equals(ticker, other.ticker);
        }

        @Override
        public int hashCode() {
            return Objects.hash(ticker);
        }

        @Override
        public String toString() {
            return ticker + " " + annualYieldPercent() + "%";
        }
    }

    public static class GovernmentBond extends FinancialAsset {
        private final double yield;

        public GovernmentBond(String ticker, double investedAmount, double yield) {
            super(ticker, investedAmount);
            this.yield = yield;
        }

        @Override
        public double annualYieldPercent() {
            return yield;
        }
    }

    public static class TechStock extends FinancialAsset {
        private final double yield;

        public TechStock(String ticker, double investedAmount, double yield) {
            super(ticker, investedAmount);
            this.yield = yield;
        }

        @Override
        public double annualYieldPercent() {
            return yield;
        }
    }

    public static void task28() {
        System.out.println("========= Завдання 28 ==========");
        Set<FinancialAsset> portfolio = new LinkedHashSet<>();
        portfolio.add(new GovernmentBond("UA-BOND", 10000, 4.5));
        portfolio.add(new GovernmentBond("US-BOND", 8000, 5.2));
        portfolio.add(new TechStock("NVDA", 5000, 12.0));
        portfolio.add(new TechStock("NVDA", 7000, 15.0));
        portfolio.add(new TechStock("OLD-TECH", 3000, 3.0));
        System.out.println("Активи: " + portfolio);
        Iterator<FinancialAsset> it = portfolio.iterator();
        while (it.hasNext()) {
            if (it.next().annualYieldPercent() < 5.0) it.remove();
        }
        double totalProfit = 0;
        for (FinancialAsset asset : portfolio) totalProfit += asset.calculateAnnualProfit();
        System.out.println("Портфель після фільтрації: " + portfolio);
        System.out.println("Річний прибуток: " + totalProfit);
    }

    public static class PrimeNumberGenerator implements Iterable<Integer> {
        private final int maxLimit;

        public PrimeNumberGenerator(int maxLimit) {
            this.maxLimit = maxLimit;
        }

        private boolean isPrime(int number) {
            if (number < 2) return false;
            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) return false;
            }
            return true;
        }

        @Override
        public Iterator<Integer> iterator() {
            return new Iterator<>() {
                private int candidate = 2;
                private Integer nextPrime = findNext();

                private Integer findNext() {
                    while (candidate <= maxLimit) {
                        int current = candidate++;
                        if (isPrime(current)) return current;
                    }
                    return null;
                }

                @Override
                public boolean hasNext() {
                    return nextPrime != null;
                }

                @Override
                public Integer next() {
                    if (!hasNext()) throw new NoSuchElementException();
                    int result = nextPrime;
                    nextPrime = findNext();
                    return result;
                }
            };
        }
    }

    public static void task29() {
        System.out.println("========= Завдання 29 ==========");
        Set<Integer> primes = new HashSet<>();
        for (int p : new PrimeNumberGenerator(100)) {
            System.out.print(p + " ");
            primes.add(p);
        }
        System.out.println();
        boolean found = false;
        for (int p : primes) {
            if (primes.contains(84 - p)) {
                System.out.println("84 = " + p + " + " + (84 - p));
                found = true;
                break;
            }
        }
        System.out.println("Пара знайдена: " + found);
    }

    public interface ElementFilter<T> {
        boolean accept(T element);
    }

    public static class FilteredIterator<T> implements Iterator<T> {
        private final Iterator<T> iterator;
        private final ElementFilter<T> filter;
        private T nextElement;
        private boolean ready;

        public FilteredIterator(Iterator<T> iterator, ElementFilter<T> filter) {
            this.iterator = iterator;
            this.filter = filter;
            advance();
        }

        private void advance() {
            ready = false;
            while (iterator.hasNext()) {
                T element = iterator.next();
                if (filter.accept(element)) {
                    nextElement = element;
                    ready = true;
                    return;
                }
            }
        }

        @Override
        public boolean hasNext() {
            return ready;
        }

        @Override
        public T next() {
            if (!ready) throw new NoSuchElementException();
            T result = nextElement;
            advance();
            return result;
        }
    }

    public static void task30() {
        System.out.println("========= Завдання 30 ==========");
        List<StudentRecord> students = List.of(
                new StudentRecord("A1", "Іван", 95),
                new StudentRecord("A2", "Олена", 82),
                new StudentRecord("A3", "Марія", 91)
        );
        Iterator<StudentRecord> studentIterator =
                new FilteredIterator<>(students.iterator(), student -> student.gpa >= 90);
        while (studentIterator.hasNext()) System.out.println(studentIterator.next());

        Set<Integer> numbers = new LinkedHashSet<>(List.of(7, 10, 14, 18, 21, 25, 28));
        Iterator<Integer> numberIterator =
                new FilteredIterator<>(numbers.iterator(), number -> number % 7 == 0);
        while (numberIterator.hasNext()) System.out.println(numberIterator.next());
    }

    public static final class Book {
        private final String isbn;
        private final String title;
        private final int year;

        public Book(String isbn, String title, int year) {
            this.isbn = isbn;
            this.title = title;
            this.year = year;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Book other)) return false;
            return Objects.equals(isbn, other.isbn);
        }

        @Override
        public int hashCode() {
            return Objects.hash(isbn);
        }

        @Override
        public String toString() {
            return title + " (" + year + ")";
        }
    }

    public static void task31() {
        System.out.println("========= Завдання 31 ==========");
        Set<Book> books = new HashSet<>();
        books.add(new Book("ISBN-1", "Java Basics", 2020));
        books.add(new Book("ISBN-2", "Algorithms", 2012));
        books.add(new Book("ISBN-3", "OOP", 2018));
        books.add(new Book("ISBN-1", "Java Basics duplicate", 2021));
        books.add(new Book("ISBN-4", "Collections", 2014));
        TreeSet<Book> sorted = new TreeSet<>(
                Comparator.comparingInt((Book book) -> book.year).reversed()
                        .thenComparing(book -> book.title)
        );
        sorted.addAll(books);
        Iterator<Book> it = sorted.iterator();
        while (it.hasNext()) {
            if (it.next().year < 2015) it.remove();
        }
        System.out.println(sorted);
    }

    public interface Calibratable {
        void calibrate();
    }

    public static abstract class AbstractSensor {
        private final String sensorId;
        private boolean active;

        public AbstractSensor(String sensorId, boolean active) {
            this.sensorId = sensorId;
            this.active = active;
        }

        public boolean isActive() {
            return active;
        }

        public void setActive(boolean active) {
            this.active = active;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof AbstractSensor other)) return false;
            return Objects.equals(sensorId, other.sensorId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(sensorId);
        }

        @Override
        public String toString() {
            return getClass().getSimpleName() + "(" + sensorId + ", active=" + active + ")";
        }
    }

    public static class TempSensor extends AbstractSensor implements Calibratable {
        public TempSensor(String id, boolean active) {
            super(id, active);
        }

        @Override
        public void calibrate() {
            System.out.println("Калібрування температурного датчика");
        }
    }

    public static class MotionSensor extends AbstractSensor {
        public MotionSensor(String id, boolean active) {
            super(id, active);
        }
    }

    public static class SmokeSensor extends AbstractSensor implements Calibratable {
        public SmokeSensor(String id, boolean active) {
            super(id, active);
        }

        @Override
        public void calibrate() {
            System.out.println("Калібрування датчика диму");
        }
    }

    public static class SmartHomeHub implements Iterable<AbstractSensor> {
        private final Set<AbstractSensor> sensors = new LinkedHashSet<>();

        public void addSensor(AbstractSensor sensor) {
            sensors.add(sensor);
        }

        @Override
        public Iterator<AbstractSensor> iterator() {
            return sensors.iterator();
        }

        public void removeOfflineSensors() {
            Iterator<AbstractSensor> it = sensors.iterator();
            while (it.hasNext()) {
                if (!it.next().isActive()) it.remove();
            }
        }

        public void calibrateAllSupported() {
            for (AbstractSensor sensor : this) {
                if (sensor instanceof Calibratable c) c.calibrate();
            }
        }
    }

    public static void task32() {
        System.out.println("========= Завдання 32 ==========");
        SmartHomeHub hub = new SmartHomeHub();
        hub.addSensor(new TempSensor("TEMP-1", true));
        hub.addSensor(new MotionSensor("MOTION-1", false));
        hub.addSensor(new SmokeSensor("SMOKE-1", true));
        hub.addSensor(new TempSensor("TEMP-2", false));
        hub.calibrateAllSupported();
        hub.removeOfflineSensors();
        for (AbstractSensor sensor : hub) System.out.println(sensor);
    }

    public static Set<String> mutualFriends(Set<String> u1, Set<String> u2) {
        return SetMathUtils.intersection(u1, u2);
    }

    public static Set<String> suggestedFriends(String user, Set<String> myFriends, Set<String> friendOfFriendSet) {
        Set<String> result = SetMathUtils.difference(friendOfFriendSet, myFriends);
        result.remove(user);
        return result;
    }

    public static int uniqueNetworkSize(List<Set<String>> allGroups) {
        Set<String> all = new HashSet<>();
        for (Set<String> group : allGroups) all.addAll(group);
        return all.size();
    }

    public static void task33() {
        System.out.println("========= Завдання 33 ==========");
        Set<String> alexFriends = new HashSet<>(List.of("Maria", "Bohdan"));
        Set<String> mariaFriends = new HashSet<>(List.of("Alex", "Bohdan", "Olena"));
        Set<String> bohdanFriends = new HashSet<>(List.of("Alex", "Maria", "Olena"));
        Set<String> olenaFriends = new HashSet<>(List.of("Maria", "Bohdan"));
        Set<String> friendsOfFriends = new HashSet<>();
        friendsOfFriends.addAll(mariaFriends);
        friendsOfFriends.addAll(bohdanFriends);
        System.out.println("Спільні друзі: " + mutualFriends(alexFriends, mariaFriends));
        System.out.println("Можливо, ви знаєте: " + suggestedFriends("Alex", alexFriends, friendsOfFriends));
        System.out.println("Розмір мережі: " + uniqueNetworkSize(
                List.of(alexFriends, mariaFriends, bohdanFriends, olenaFriends)));
    }

    public static void task34() {
        System.out.println("========= Завдання 34 ==========");
        int[][] matrix = {
                {1, 0, 3, 4, 5},
                {2, 3, 0, 5, 6},
                {7, 8, 9, 0, 1},
                {3, 0, 5, 6, 7}
        };
        TreeSet<Integer> unique = new TreeSet<>();
        Set<Integer> firstRow = new HashSet<>();
        Set<Integer> lastRow = new HashSet<>();
        List<String> zeroCoordinates = new ArrayList<>();
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                unique.add(matrix[r][c]);
                if (matrix[r][c] == 0) zeroCoordinates.add(r + "," + c);
                if (r == 0) firstRow.add(matrix[r][c]);
                if (r == matrix.length - 1) lastRow.add(matrix[r][c]);
            }
        }
        ListIterator<String> lit = zeroCoordinates.listIterator();
        while (lit.hasNext()) {
            String[] coordinates = lit.next().split(",");
            lit.set("[row=" + coordinates[0] + ", col=" + coordinates[1] + "]");
        }
        System.out.println("Унікальні значення: " + unique);
        System.out.println("Перетин першого й останнього рядків: " + SetMathUtils.intersection(firstRow, lastRow));
        System.out.println("Координати нулів: " + zeroCoordinates);
    }

    public static final class EmailMessage {
        private final String id;
        private final String senderDomain;
        private final String subject;
        private final double spamScore;

        public EmailMessage(String id, String senderDomain, String subject, double spamScore) {
            this.id = id;
            this.senderDomain = senderDomain;
            this.subject = subject;
            this.spamScore = spamScore;
        }

        @Override
        public String toString() {
            return id + " " + senderDomain + " " + subject;
        }
    }

    public static void task35() {
        System.out.println("========= Завдання 35 ==========");
        Set<String> blacklistedDomains = Set.of("spam.example", "bad.example");
        List<EmailMessage> inbox = new ArrayList<>(List.of(
                new EmailMessage("E1", "mail.example", "Hello", 0.1),
                new EmailMessage("E2", "spam.example", "Prize", 0.2),
                new EmailMessage("E3", "mail.example", "Offer", 0.9),
                new EmailMessage("E1", "mail.example", "Duplicate", 0.1),
                new EmailMessage("E4", "work.example", "Meeting", 0.2),
                new EmailMessage("E5", "bad.example", "Notice", 0.3),
                new EmailMessage("E6", "work.example", "Report", 0.4)
        ));
        Set<String> seenIds = new HashSet<>();
        int blacklisted = 0;
        int spam = 0;
        int duplicates = 0;
        Iterator<EmailMessage> it = inbox.iterator();
        while (it.hasNext()) {
            EmailMessage email = it.next();
            if (blacklistedDomains.contains(email.senderDomain)) {
                it.remove();
                blacklisted++;
            } else if (email.spamScore >= 0.8) {
                it.remove();
                spam++;
            } else if (!seenIds.add(email.id)) {
                it.remove();
                duplicates++;
            }
        }
        System.out.println("Доставлено: " + inbox.size());
        System.out.println("Чорний список: " + blacklisted);
        System.out.println("Спам: " + spam);
        System.out.println("Дублікати: " + duplicates);
        System.out.println(inbox);
    }

    public static class Interval implements Comparable<Interval> {
        private final double start;
        private final double end;

        public Interval(double start, double end) {
            if (start > end) throw new IllegalArgumentException("start має бути <= end");
            this.start = start;
            this.end = end;
        }

        @Override
        public int compareTo(Interval other) {
            int result = Double.compare(start, other.start);
            return result != 0 ? result : Double.compare(end, other.end);
        }

        @Override
        public String toString() {
            return "[" + start + "; " + end + "]";
        }
    }

    public static void task36() {
        System.out.println("========= Завдання 36 ==========");
        TreeSet<Interval> intervals = new TreeSet<>();
        intervals.add(new Interval(1, 4));
        intervals.add(new Interval(2, 6));
        intervals.add(new Interval(8, 10));
        intervals.add(new Interval(9, 12));
        intervals.add(new Interval(1, 4));
        intervals.add(new Interval(14, 16));
        intervals.add(new Interval(15, 20));
        List<Interval> merged = new ArrayList<>();
        Iterator<Interval> it = intervals.iterator();
        while (it.hasNext()) {
            Interval current = it.next();
            if (merged.isEmpty()) {
                merged.add(new Interval(current.start, current.end));
            } else {
                Interval previous = merged.get(merged.size() - 1);
                if (current.start <= previous.end) {
                    merged.set(merged.size() - 1,
                            new Interval(previous.start, Math.max(previous.end, current.end)));
                } else {
                    merged.add(new Interval(current.start, current.end));
                }
            }
        }
        double totalLength = 0;
        for (Interval interval : merged) totalLength += interval.end - interval.start;
        System.out.println("Об'єднані інтервали: " + merged);
        System.out.println("Сумарна довжина: " + totalLength);
    }

    public interface InternationalFlight {
        String getDestinationCountry();
    }

    public static abstract class AbstractFlight {
        private final String flightCode;
        private final int delayMinutes;

        public AbstractFlight(String flightCode, int delayMinutes) {
            this.flightCode = flightCode;
            this.delayMinutes = delayMinutes;
        }

        public int getDelayMinutes() {
            return delayMinutes;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof AbstractFlight other)) return false;
            return Objects.equals(flightCode, other.flightCode);
        }

        @Override
        public int hashCode() {
            return Objects.hash(flightCode);
        }
    }

    public static class DomesticFlight extends AbstractFlight {
        public DomesticFlight(String code, int delay) {
            super(code, delay);
        }
    }

    public static class InternationalCharterFlight extends AbstractFlight implements InternationalFlight {
        private final String destinationCountry;

        public InternationalCharterFlight(String code, int delay, String destinationCountry) {
            super(code, delay);
            this.destinationCountry = destinationCountry;
        }

        @Override
        public String getDestinationCountry() {
            return destinationCountry;
        }
    }

    public static void task37() {
        System.out.println("========= Завдання 37 ==========");
        Set<AbstractFlight> schedule = new LinkedHashSet<>();
        schedule.add(new DomesticFlight("UA101", 30));
        schedule.add(new DomesticFlight("UA102", 210));
        schedule.add(new InternationalCharterFlight("INT201", 45, "Польща"));
        schedule.add(new InternationalCharterFlight("INT202", 190, "Німеччина"));
        schedule.add(new InternationalCharterFlight("INT203", 80, "Туреччина"));
        Iterator<AbstractFlight> it = schedule.iterator();
        while (it.hasNext()) {
            if (it.next().getDelayMinutes() > 180) it.remove();
        }
        TreeSet<String> countries = new TreeSet<>();
        for (AbstractFlight flight : schedule) {
            if (flight instanceof InternationalFlight international) {
                countries.add(international.getDestinationCountry());
            }
        }
        System.out.println("Країни призначення: " + countries);
    }

    public static final class TradeOrder {
        private final String orderId;
        private final String pair;
        private final double price;
        private final double volume;

        public TradeOrder(String orderId, String pair, double price, double volume) {
            this.orderId = orderId;
            this.pair = pair;
            this.price = price;
            this.volume = volume;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof TradeOrder other)) return false;
            return Objects.equals(orderId, other.orderId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(orderId);
        }

        @Override
        public String toString() {
            return orderId + " " + pair + " " + price + " x " + volume;
        }
    }

    public static void task38() {
        System.out.println("========= Завдання 38 ==========");
        Set<String> binancePairs = new HashSet<>(List.of("BTC/USDT", "ETH/USDT", "SOL/USDT"));
        Set<String> krakenPairs = new HashSet<>(List.of("BTC/USDT", "ETH/USDT", "XRP/USD"));
        Set<String> arbitragePairs = SetMathUtils.intersection(binancePairs, krakenPairs);
        System.out.println("Спільні пари: " + arbitragePairs);
        System.out.println("Ексклюзивні пари: " + SetMathUtils.symmetricDifference(binancePairs, krakenPairs));
        List<TradeOrder> orders = new ArrayList<>(List.of(
                new TradeOrder("O1", "BTC/USDT", 65000, 0.2),
                new TradeOrder("O2", "ETH/USDT", 3500, 1.5),
                new TradeOrder("O3", "SOL/USDT", 150, 10),
                new TradeOrder("O4", "XRP/USD", 0.6, 100),
                new TradeOrder("O5", "BTC/USDT", 64000, 0)
        ));
        double liquidity = 0;
        Iterator<TradeOrder> it = orders.iterator();
        while (it.hasNext()) {
            TradeOrder order = it.next();
            if (!arbitragePairs.contains(order.pair) || order.volume <= 0) {
                it.remove();
            } else {
                liquidity += order.price * order.volume;
            }
        }
        System.out.println("Валідні ордери: " + orders);
        System.out.println("Сумарна ліквідність: " + liquidity);
    }

    public interface Poisonable {
        boolean isPoisoned();
        void tickPoison();
    }

    public interface Regenerating {
        void healTurn();
    }

    public static abstract class RpgHero {
        private final String name;
        protected int hp;
        private final Set<String> activeBuffs = new HashSet<>();

        public RpgHero(String name, int hp) {
            this.name = name;
            this.hp = hp;
        }

        public void addBuff(String buff) {
            activeBuffs.add(buff);
        }

        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return name + " HP=" + hp + " buffs=" + activeBuffs;
        }
    }

    public static class Warrior extends RpgHero implements Regenerating {
        public Warrior(String name, int hp) {
            super(name, hp);
        }

        @Override
        public void healTurn() {
            hp += 5;
        }
    }

    public static class Mage extends RpgHero implements Poisonable {
        private boolean poisoned = true;

        public Mage(String name, int hp) {
            super(name, hp);
        }

        @Override
        public boolean isPoisoned() {
            return poisoned;
        }

        @Override
        public void tickPoison() {
            if (poisoned) hp -= 8;
        }
    }

    public static class Ranger extends RpgHero implements Poisonable, Regenerating {
        private boolean poisoned = false;

        public Ranger(String name, int hp) {
            super(name, hp);
        }

        @Override
        public boolean isPoisoned() {
            return poisoned;
        }

        @Override
        public void tickPoison() {
            if (poisoned) hp -= 5;
        }

        @Override
        public void healTurn() {
            hp += 3;
        }
    }

    public static void task39() {
        System.out.println("========= Завдання 39 ==========");
        List<RpgHero> party = new ArrayList<>(List.of(
                new Warrior("Warrior", 30),
                new Mage("Mage", 18),
                new Ranger("Ranger", 25)
        ));
        for (int turn = 1; turn <= 3; turn++) {
            System.out.println("Хід " + turn);
            Iterator<RpgHero> it = party.iterator();
            while (it.hasNext()) {
                RpgHero hero = it.next();
                hero.addBuff("HASTE");
                if (hero instanceof Poisonable p && p.isPoisoned()) p.tickPoison();
                if (hero instanceof Regenerating r) r.healTurn();
                if (hero.hp <= 0) {
                    System.out.println(hero.getName() + " вибуває");
                    it.remove();
                } else {
                    System.out.println(hero);
                }
            }
        }
    }
}

