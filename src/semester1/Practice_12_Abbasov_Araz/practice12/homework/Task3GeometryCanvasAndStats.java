package semester1.Practice_12_Abbasov_Araz.practice12.homework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

public class Task3GeometryCanvasAndStats {
    public static void main(String[] args) {
        System.out.println("================ 📐 ГЕОМЕТРИЧНЕ ПОЛОТНО: ООП + КОЛЕКЦІЇ 📐 ================");
        GeometryCanvas canvas1 = new GeometryCanvas("Головне полотно");

        Shape[] figures = {
                new Circle("C-1", "Red", 3.0),
                new Circle("C-1", "Blue", 5.0),
                new Rectangle("R-1", "Blue", 4.0, 5.0),
                new Rectangle("R-2", "Green", 2.0, 3.0),
                new RightTriangle("T-1", "Red", 3.0, 4.0),
                new RightTriangle("T-2", "Yellow", 6.0, 8.0)
        };

        System.out.println("Додавання фігур на '" + canvas1.getTitle() + "':");
        for (Shape shape : figures) {
            if (canvas1.addShape(shape)) {
                System.out.println("  ✅ Додано: " + shape);
            } else {
                System.out.println("  ⚠️ Відхилено (дублікат ID): " + shape.getId());
            }
        }

        printStatistics("[ДО ОЧИЩЕННЯ]", canvas1);

        System.out.println();
        System.out.println(">>> Видалення фігур із площею < 10.0 через Iterator.remove()...");
        canvas1.removeSmallShapes(10.0);

        printStatistics("[ПІСЛЯ ОЧИЩЕННЯ]", canvas1);

        HashSet<String> palette2 = new HashSet<>();
        palette2.add("Blue");
        palette2.add("Yellow");
        palette2.add("Purple");

        HashSet<String> colors1 = canvas1.getUniqueColors();
        HashSet<String> commonColors = new HashSet<>(colors1);
        commonColors.retainAll(palette2);

        HashSet<String> onlyCanvas1 = new HashSet<>(colors1);
        onlyCanvas1.removeAll(palette2);

        HashSet<String> allColors = new HashSet<>(colors1);
        allColors.addAll(palette2);

        System.out.println();
        System.out.println("--- Порівняння палітр (HashSet) ---");
        System.out.println("  Палітра полотна 2 [3]:       " + formatColors(palette2));
        System.out.println("  Спільні кольори (C1 ∩ C2):   " + formatColors(commonColors));
        System.out.println("  Тільки на полотні 1 (C1 \\ C2): " + formatColors(onlyCanvas1));
        System.out.println("  Усі кольори разом (C1 U C2): " + formatColors(allColors));
        System.out.println("============================================================================");
    }

    private static void printStatistics(String heading, GeometryCanvas canvas) {
        System.out.println();
        System.out.println(heading);
        System.out.printf("  Фігур на полотні: %d | Сумарна площа: %.2f | Сумарний периметр: %.2f%n",
                canvas.getShapesCopy().size(), canvas.getTotalArea(), canvas.getTotalPerimeter());
        HashSet<String> colors = canvas.getUniqueColors();
        System.out.println("  Унікальні кольори [" + colors.size() + "]: " + formatColors(colors));
    }

    private static String formatColors(HashSet<String> colors) {
        String[] preferredOrder = {"Red", "Blue", "Green", "Yellow", "Purple"};
        ArrayList<String> ordered = new ArrayList<>();
        for (String color : preferredOrder) {
            if (colors.contains(color)) {
                ordered.add(color);
            }
        }
        for (String color : colors) {
            if (!ordered.contains(color)) {
                ordered.add(color);
            }
        }
        return ordered.toString();
    }
}

abstract class Shape {
    private final String id;
    private final String color;

    public Shape(String id, String color) {
        this.id = Objects.requireNonNull(id);
        this.color = Objects.requireNonNull(color);
    }

    public String getId() {
        return id;
    }

    public String getColor() {
        return color;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Shape)) {
            return false;
        }
        Shape shape = (Shape) o;
        return id.equals(shape.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

class Circle extends Shape {
    private final double radius;

    public Circle(String id, String color, double radius) {
        super(id, color);
        if (radius <= 0) {
            throw new IllegalArgumentException("Радіус має бути більшим за 0");
        }
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle[" + getId() + ", " + getColor() + ", r=" + radius + "]";
    }
}

class Rectangle extends Shape {
    private final double width;
    private final double height;

    public Rectangle(String id, String color, double width, double height) {
        super(id, color);
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Сторони прямокутника мають бути більшими за 0");
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return "Rectangle[" + getId() + ", " + getColor() + ", " + width + "x" + height + "]";
    }
}

class RightTriangle extends Shape {
    private final double legA;
    private final double legB;

    public RightTriangle(String id, String color, double legA, double legB) {
        super(id, color);
        if (legA <= 0 || legB <= 0) {
            throw new IllegalArgumentException("Катети мають бути більшими за 0");
        }
        this.legA = legA;
        this.legB = legB;
    }

    @Override
    public double getArea() {
        return legA * legB / 2;
    }

    @Override
    public double getPerimeter() {
        return legA + legB + Math.sqrt(legA * legA + legB * legB);
    }

    @Override
    public String toString() {
        return "RightTriangle[" + getId() + ", " + getColor() + ", " + legA + "x" + legB + "]";
    }
}

class GeometryCanvas {
    private String title;
    private ArrayList<Shape> shapes = new ArrayList<>();
    private HashSet<String> usedIds = new HashSet<>();

    public GeometryCanvas(String title) {
        this.title = Objects.requireNonNull(title);
    }

    public String getTitle() {
        return title;
    }

    public boolean addShape(Shape s) {
        if (s == null || !usedIds.add(s.getId())) {
            return false;
        }
        shapes.add(s);
        return true;
    }

    public int removeSmallShapes(double minArea) {
        int removed = 0;
        Iterator<Shape> it = shapes.iterator();
        while (it.hasNext()) {
            Shape s = it.next();
            if (s.getArea() < minArea) {
                System.out.printf("  🗑️ Видалено: %s (площа %.2f)%n", s.getId(), s.getArea());
                it.remove();
                usedIds.remove(s.getId());
                removed++;
            }
        }
        return removed;
    }

    public double getTotalArea() {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.getArea();
        }
        return total;
    }

    public double getTotalPerimeter() {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.getPerimeter();
        }
        return total;
    }

    public HashSet<String> getUniqueColors() {
        HashSet<String> colors = new HashSet<>();
        for (Shape shape : shapes) {
            colors.add(shape.getColor());
        }
        return colors;
    }

    public ArrayList<Shape> getShapesCopy() {
        return new ArrayList<>(shapes);
    }
}
