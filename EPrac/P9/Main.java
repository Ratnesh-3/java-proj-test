package EPrac.P9;

public class Main {
    public static void main(String[] args) {

        try {
            int a = 10, b = 0;
            if (b == 0) {
                throw new DivisionByZeroException("Division by Zero is not allowed");
            }
            int res = a/b;
            System.out.println(res);

        } catch (DivisionByZeroException e) {
            System.out.println("Caught exc : " + e.getMessage());
        }
        finally {
            System.out.println("division by zero exception resolved!");
        }


    }
}
