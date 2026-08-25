// Q2 (continued): Demonstrate the "shapes" package classes.
import shapes.Shape;
import shapes.Circle;
import shapes.Rectangle;

public class Q2_Demo {
    public static void main(String[] args) {
        Shape circle = new Circle(4);
        Shape rect = new Rectangle(5, 6);

        System.out.printf("Circle -> area: %.2f, perimeter: %.2f%n", circle.area(), circle.perimeter());
        System.out.printf("Rectangle -> area: %.2f, perimeter: %.2f%n", rect.area(), rect.perimeter());
    }
}
