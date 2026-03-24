package P11;

public class Main {
    public static void main(String[] args) {

        myThread mt1 = new myThread();
        myThread mt2 = new myThread();

        Thread t1 = new Thread(mt1);
        Thread t2 = new Thread(mt2);

        t1.start();
        t2.start();
    }
}
