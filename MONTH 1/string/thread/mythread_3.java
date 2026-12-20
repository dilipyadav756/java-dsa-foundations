package thread;
class MyRnnable implements Runnable {

    public void run() {
        System.out.println(Thread.currentThread().getName());
    }
}
public class mythread_3 {
    public static void main(String[] args) {
        MyRunnable obj = new MyRunnable();

        Thread t1 = new Thread(obj, "First Thread");

        t1.start();
    }
}
