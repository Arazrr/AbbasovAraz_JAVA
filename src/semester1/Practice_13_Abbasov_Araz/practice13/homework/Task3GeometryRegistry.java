package semester1.Practice_13_Abbasov_Araz.practice13.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

public class Task3GeometryRegistry {

    static abstract class Shape {
        private String id;
        private String color;

        Shape(String id, String color) {
            this.id = id;
            this.color = color;
        }

        public String getId() {
            return id;
        }

        public String getColor() {
            return color;
        }

        public abstract String getType();

        public abstract double getArea();
    }

    static class Circle extends Shape {
        private double radius;

        Circle(String id, String color, double radius) {
            super(id, color);
            if (radius <= 0) {
                throw new IllegalArgumentException("Радіус має бути додатним");
            }
            this.radius = radius;
        }

        @Override
        public String getType() {
            return "Коло";
        }

        @Override
        public double getArea() {
            return Math.PI * radius * radius;
        }
    }

    static class Rectangle extends Shape {
        private double width;
        private double height;

        Rectangle(String id, String color, double width, double height) {
            super(id, color);
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Ширина і висота мають бути додатними");
            }
            this.width = width;
            this.height = height;
        }

        @Override
        public String getType() {
            return "Прямокутник";
        }

        @Override
        public double getArea() {
            return width * height;
        }
    }

    static class ShapeRegistry {
        private HashMap<String, Shape> shapesById = new HashMap<>();

        public boolean addShape(Shape s) {
            if (s == null || shapesById.containsKey(s.getId())) {
                return false;
            }
            shapesById.put(s.getId(), s);
            return true;
        }

        public Shape findById(String id) {
            return shapesById.get(id);
        }

        public int removeSmallShapes(double minArea) {
            int removed = 0;
            Iterator<Map.Entry<String, Shape>> it = shapesById.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Shape> entry = it.next();
                if (entry.getValue().getArea() < minArea) {
                    it.remove();
                    removed++;
                }
            }
            return removed;
        }

        public double getTotalArea() {
            double total = 0;
            for (Shape s : shapesById.values()) {
                total += s.getArea();
            }
            return total;
        }

        public HashMap<String, Double> getAreaByType() {
            HashMap<String, Double> areaByType = new HashMap<>();
            for (Shape s : shapesById.values()) {
                areaByType.put(s.getType(), areaByType.getOrDefault(s.getType(), 0.0) + s.getArea());
            }
            return areaByType;
        }

        public HashMap<String, Integer> countByColor() {
            HashMap<String, Integer> countByColor = new HashMap<>();
            for (Shape s : shapesById.values()) {
                countByColor.put(s.getColor(), countByColor.getOrDefault(s.getColor(), 0) + 1);
            }
            return countByColor;
        }

        public HashMap<String, Shape> getShapesCopy() {
            return new HashMap<>(shapesById);
        }

        public int size() {
            return shapesById.size();
        }
    }

    private static String f(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    private static String areaMapToString(HashMap<String, Double> map) {
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, Double> entry : map.entrySet()) {
            if (!first) {
                sb.append(", ");
            }
            sb.append(entry.getKey()).append("=").append(f(entry.getValue()));
            first = false;
        }
        return sb.append("}").toString();
    }

    public static void main(String[] args) {
        System.out.println("Завдання 3 (4 бали): Реєстр геометричних фігур (ShapeRegistry)");
        System.out.println("Контекст: У графічному редакторі фігури зберігаються у ShapeRegistry у мапі HashMap<String, Shape> за їхнім");
        System.out.println("унікальним id. Редактор уміє миттєво знаходити фігуру за id, видаляти надто малі фігури та будувати зведені звіти");
        System.out.println("(сумарна площа по кожному типу фігур і кількість фігур кожного кольору).");
        System.out.println("Що необхідно зробити:");
        System.out.println("1. Створіть abstract class Shape (приватні id, color; абстрактні getType() і getArea()) та 2 компактні підкласи:");
        System.out.println("   - Circle (radius > 0): getType() -> \"Коло\", getArea() -> pi * r^2;");
        System.out.println("   - Rectangle (width > 0, height > 0): getType() -> \"Прямокутник\", getArea() -> w * h.");
        System.out.println("2. Створіть клас ShapeRegistry:");
        System.out.println("   - private HashMap<String, Shape> shapesById = new HashMap<>();");
        System.out.println("   - boolean addShape(Shape s): додає, лише якщо s != null і ключа s.getId() ще немає.");
        System.out.println("   - Shape findById(String id): повертає shapesById.get(id).");
        System.out.println("   - int removeSmallShapes(double minArea): через Iterator<Map.Entry<String, Shape>> видаляє всі фігури");
        System.out.println("     з getArea() < minArea і повертає кількість видалених.");
        System.out.println("   - double getTotalArea(): сумарна площа всіх фігур через shapesById.values().");
        System.out.println("   - HashMap<String, Double> getAreaByType(): групує та підсумовує площі за shape.getType() через getOrDefault(..., 0.0) + area.");
        System.out.println("   - HashMap<String, Integer> countByColor(): рахує кількість фігур кожного кольору через getOrDefault(..., 0) + 1.");
        System.out.println("   - HashMap<String, Shape> getShapesCopy(): захисна копія new HashMap<>(shapesById).");
        System.out.println("3. У main додайте 5 фігур (+ 1 дублікат ID):");
        System.out.println("   - C-1: Circle(\"C-1\", \"Синій\", 3.0) (площа 28.27)");
        System.out.println("   - C-2: Circle(\"C-2\", \"Червоний\", 1.5) (площа 7.07)");
        System.out.println("   - R-1: Rectangle(\"R-1\", \"Синій\", 5.0, 4.0) (площа 20.00)");
        System.out.println("   - R-2: Rectangle(\"R-2\", \"Зелений\", 2.0, 3.0) (площа 6.00)");
        System.out.println("   - R-3: Rectangle(\"R-3\", \"Червоний\", 6.0, 3.0) (площа 18.00)");
        System.out.println("   - Дублікат: Circle(\"C-1\", \"Жовтий\", 10.0) (має бути відхилений!).");
        System.out.println("   - Викличте removeSmallShapes(10.0) і виведіть оновлену статистику (getAreaByType(), countByColor()).");
        System.out.println();
        System.out.println("---------------------------- ВИКОНАННЯ ----------------------------");
        System.out.println();

        ShapeRegistry registry = new ShapeRegistry();

        System.out.println("================ 📐 РЕЄСТР ГЕОМЕТРИЧНИХ ФІГУР ================");

        registry.addShape(new Circle("C-1", "Синій", 3.0));
        registry.addShape(new Circle("C-2", "Червоний", 1.5));
        registry.addShape(new Rectangle("R-1", "Синій", 5.0, 4.0));
        registry.addShape(new Rectangle("R-2", "Зелений", 2.0, 3.0));
        registry.addShape(new Rectangle("R-3", "Червоний", 6.0, 3.0));

        Shape duplicate = new Circle("C-1", "Жовтий", 10.0);
        if (!registry.addShape(duplicate)) {
            System.out.println("  ⚠️ Відхилено дублікат ID: " + duplicate.getId() + " вже існує в реєстрі!");
        }

        System.out.println("  До очищення: " + registry.size() + " фігур | Загальна площа: " + f(registry.getTotalArea()));

        Shape found = registry.findById("R-1");
        System.out.println("  Пошук за ID \"R-1\": " + found.getType() + " [" + found.getColor() + ", площа = " + f(found.getArea()) + "]");

        System.out.println();
        System.out.println("--- Очищення малих фігур (площа < 10.0) через Iterator ---");

        HashMap<String, Shape> before = registry.getShapesCopy();
        int removed = registry.removeSmallShapes(10.0);

        ArrayList<String> removedIds = new ArrayList<>();
        for (String id : before.keySet()) {
            if (registry.findById(id) == null) {
                removedIds.add(id);
            }
        }
        Collections.sort(removedIds);

        System.out.println("  🗑️ Видалено фігур: " + removed + " (" + String.join(", ", removedIds) + ")");
        System.out.println("  Залишилось фігур: " + registry.size() + " | Загальна площа: " + f(registry.getTotalArea()));

        System.out.println();
        System.out.println("--- Зведена аналітика (HashMap) ---");
        System.out.println("  Площа за типом:   " + areaMapToString(registry.getAreaByType()));
        System.out.println("  Кількість кольорів: " + registry.countByColor());
        System.out.println("==============================================================");
    }
}
