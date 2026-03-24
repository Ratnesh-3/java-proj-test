package P11;

public class myThread implements Runnable {

    @Override
    public void run() {
        for(int i = 1;i<=5;i++){
            System.out.println("Thread " + Thread.currentThread().getId() + ": " + i);
            try{
                Thread.sleep(500);
            }
            catch(InterruptedException e){
                e.printStackTrace();;
            }
        }
    }
}
