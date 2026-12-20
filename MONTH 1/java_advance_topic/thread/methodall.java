package thread;

class MyThread1111 extends Thread {

    @Override
    public void run() {
       for (int i = 1; i <= 5; i++) {
           System.out.println(i);
       }
        try{
            Thread.sleep(2000);

        }catch (InterruptedException e){}
    }



}

public class methodall {

    public static void main(String[] args) throws InterruptedException {

        MyThread1111 t1 = new MyThread1111();

        t1.start();

t1.join();
        System.out.println("hii");
    }
}