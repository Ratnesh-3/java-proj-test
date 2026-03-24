package EPrac.P6;

public class Circle extends Shape {

    private double radius;
    public Circle(double radius){
        this.radius = radius;
    }

    @Override
    double area(){
        return Math.PI * Math.pow(radius,2);
    }

    @Override
    double per() {
        return Math.PI * 2 * radius;
    }
}

