
package thread;

class Ba extends Thread {

    public void run() {

        String name = Thread.currentThread().getName();

        for (int i = 0; i <= 3; i++) {
            System.out.println(name);
        }
    }
}

public class joinmethod {

    public static void main(String[] args) {

        Ba t1 = new Ba();
        Ba t2 = new Ba();

        t1.setName("thread A");
        t2.setName("thread B");

        t2.start();

        try {
            t2.join();
        }
        catch (InterruptedException i) {
            Thread.currentThread().interrupt();
        }

        t1.start();
    }
}
