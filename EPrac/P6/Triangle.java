package EPrac.P6;

public class Triangle extends Shape {

    private int s1,s2,s3;
    public Triangle(int s1,int s2, int s3){
        this.s1 = s1;
        this.s2=s2;
        this.s3=s3;
    }

    @Override
    double area() {
        double s = (s1+s2+s3)/2;
        return Math.sqrt(s*(s-s1)*(s-s2)*s-s3);
    }

    @Override
    double per() {
        return s1+s2+s3;
    }
}
