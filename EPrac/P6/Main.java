package EPrac.P6;

public class Main {
    public static void main(String[] args) {

        Circle c = new Circle(5);
        Triangle t = new Triangle(3,4,5);

        System.out.println("CircleArea = " + c.area());
        System.out.println("CirclePerimeter = " + c.per());

        System.out.println("TriangleArea= " + t.area());
        System.out.println("TrianglePerimeter= " + t.per());
    }

}
