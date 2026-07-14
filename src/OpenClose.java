interface Shape{
    double calculateArea();
}
 class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}
class Rectangles implements Shape {
    private double length;
    private double width;

    public Rectangles(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}
    class AreaCal {
    public double calculateArea(Shape shape) {
        return shape.calculateArea();
    }
}
public class OpenClose{
    public static void main(String[] args){
        AreaCal calculator = new AreaCal();

        Shape circle = new Circle(5);
        Shape rectangle = new Rectangles(4, 6);

        System.out.println("Circle area: " + calculator.calculateArea(circle));
        System.out.println("Rectangle area: " + calculator.calculateArea(rectangle));
    }
}