interface TwoDShape {
    double calculateArea();
}
interface ThreeDShape extends TwoDShape {
    double calculateVolume();
}
class Square implements TwoDShape {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double calculateArea() {
        return side * side;
    }
}
class Rectangle implements TwoDShape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}
class Cube implements ThreeDShape {
    private double side;

    public Cube(double side) {
        this.side = side;
    }

    @Override
    public double calculateArea() {
        return 6 * side * side;
    }

    @Override
    public double calculateVolume() {
        return side * side * side;
    }
}public class ISP {
    public static void main(String[] args) {
        TwoDShape square = new Square(4);
        System.out.println("Square area: " + square.calculateArea());

        ThreeDShape cube = new Cube(3);
        System.out.println("Cube area: " + cube.calculateArea());
        System.out.println("Cube volume: " + cube.calculateVolume());
    }
}