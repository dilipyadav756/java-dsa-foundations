class MyRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("MyRunnable thread is running");
    }
}

class MyRunnable2 implements Runnable {
    @Override
    public void run() {
        System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");System.out.println("MyRunnable2 thread is running");
    }
}

public class MYrunnablethread {
    public static void main(String[] args) {

        MyRunnable bullet1 = new MyRunnable();
        Thread gun1 = new Thread(bullet1);

        MyRunnable2 bullet2 = new MyRunnable2();
        Thread gun2 = new Thread(bullet2);

        gun1.start();
        gun2.start();
    }
}