package thread;

public class demo {
    public static void main(String[] args) {
    MyThread T1 = new MyThread();
    T1.start();
    }
}
class MyThread extends Thread{
    @Override
    public void run() {
        System.out.   println("thread start");
    }
    // t.start() = jvm ask os to create a new thread --> thread get stack/pc spaces -->
}
class MyRunnable implements Runnable{
    @Override
    public void run() {
        System.out.   println("thread start");
    }
}
