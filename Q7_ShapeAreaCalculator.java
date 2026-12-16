abstract class Shape {
    protected String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();

    void display() {
        System.out.println(name + " area: " + area());
    }
}

class Circle extends Shape {
    private double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double length;
    private double width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    private double base;
    private double height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class Q7_ShapeAreaCalculator {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(8, 5)
        };

        Shape largest = shapes[0];
        System.out.println("Areas:");
        for (Shape shape : shapes) {
            shape.display();
            if (shape.area() > largest.area()) {
                largest = shape;
            }
        }

        System.out.println("\\nLargest area belongs to: " + largest.name);
        System.out.println("Largest area: " + largest.area());
    }
}

// Shape is abstract because a generic Shape has no specific formula or
// meaningful dimensions. Create concrete shapes such as Circle instead.
