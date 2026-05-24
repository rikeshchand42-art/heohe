public class Main {

    public static void main(String[] args) {

        Rectangle r = new Rectangle(10, 5);

        System.out.println("Rectangle Area = " + r.calculateArea());
        System.out.println("Rectangle Perimeter = " + r.calculatePerimeter());

        Circle c = new Circle(7);

        System.out.println("Circle Area = " + c.calculateArea());
        System.out.println("Circle Circumference = " + c.calculateCircumference());
    }
}