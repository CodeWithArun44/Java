// =========================================================================
// PART 1: Broken Design (Relying on Overloading / Static Dispatch)
// =========================================================================
class Shape {
    public String getName() {
        return "Generic Shape";
    }
}

class Circle extends Shape {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public String getName() {
        return "Circle(r=" + radius + ")";
    }
}

class Square extends Shape {
    private final double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public String getName() {
        return "Square(s=" + side + ")";
    }
}

class BrokenRenderer {
    // Overloaded methods are resolved strictly at COMPILE TIME using the reference type
    public String draw(Shape s) {
        return "BrokenRenderer.draw(Shape)  -> drew generic " + s.getName();
    }

    public String draw(Circle c) {
        return "BrokenRenderer.draw(Circle) -> drew specific " + c.getName();
    }

    public String draw(Square sq) {
        return "BrokenRenderer.draw(Square) -> drew specific " + sq.getName();
    }
}

// =========================================================================
// PART 2: Fixed Design (Method Overriding / Dynamic Runtime Dispatch)
// =========================================================================
abstract class PolymorphicShape {
    // Overridable instance method resolved at RUNTIME using the actual object type
    public abstract String render();
}

class PolymorphicCircle extends PolymorphicShape {
    private final double radius;

    public PolymorphicCircle(double radius) {
        this.radius = radius;
    }

    @Override
    public String render() {
        return "PolymorphicCircle.render()  -> drew specific Circle(r=" + radius + ")";
    }
}

class PolymorphicSquare extends PolymorphicShape {
    private final double side;

    public PolymorphicSquare(double side) {
        this.side = side;
    }

    @Override
    public String render() {
        return "PolymorphicSquare.render()  -> drew specific Square(s=" + side + ")";
    }
}

class FixedRenderer {
    // Single clean entry point delegates dynamically to the runtime object's overridden method
    public String draw(PolymorphicShape shape) {
        return shape.render();
    }
}

// =========================================================================
// Main Comparison Runner
// =========================================================================
public class OverloadingMeetsInheritance {
    public static void main(String[] args) {
        BrokenRenderer brokenRenderer = new BrokenRenderer();
        FixedRenderer fixedRenderer = new FixedRenderer();

        // a) Variables declared with compile-time type Shape, holding Circle / Square objects
        Shape s1 = new Circle(5.0);
        Shape s2 = new Square(4.0);
        Circle directCircle = new Circle(5.0); // Compile-time type is Circle

        PolymorphicShape f1 = new PolymorphicCircle(5.0);
        PolymorphicShape f2 = new PolymorphicSquare(4.0);
        PolymorphicCircle directFixedCircle = new PolymorphicCircle(5.0);

        System.out.println("========================================================================================================================");
        System.out.printf("%-58s | %-58s%n", "BROKEN VERSION (Overloading / Compile-Time)", "FIXED VERSION (Overriding / Runtime)");
        System.out.println("========================================================================================================================");

        // Case 1: Declared as Shape, holds Circle
        System.out.printf("%-58s | %-58s%n",
                brokenRenderer.draw(s1),
                fixedRenderer.draw(f1));

        // Case 2: Declared as Shape, holds Square
        System.out.printf("%-58s | %-58s%n",
                brokenRenderer.draw(s2),
                fixedRenderer.draw(f2));

        // Case 3: Declared directly as Circle, holds Circle
        System.out.printf("%-58s | %-58s%n",
                brokenRenderer.draw(directCircle),
                fixedRenderer.draw(directFixedCircle));

        System.out.println("========================================================================================================================");

        // Demonstrating loop over a Shape[] array
        System.out.println("\n--- Array Iteration Comparison (Shape[] holding mixed subtypes) ---");
        Shape[] brokenShapes = { new Circle(2.5), new Square(3.0), new Shape() };
        PolymorphicShape[] fixedShapes = { new PolymorphicCircle(2.5), new PolymorphicSquare(3.0) };

        for (int i = 0; i < fixedShapes.length; i++) {
            System.out.printf("%-58s | %-58s%n",
                    brokenRenderer.draw(brokenShapes[i]),
                    fixedRenderer.draw(fixedShapes[i]));
        }
    }
}