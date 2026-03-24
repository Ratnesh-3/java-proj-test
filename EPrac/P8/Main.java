package EPrac.P8;

public class Main {
    public static void main(String[] args) {

        Outer outerObj = new Outer();
        outerObj.display();

        Outer.Inner innerObj = outerObj.new Inner();
        innerObj.display();
    }
}
