package thread;

public class lab8mainthread {

    public static void main(String[] args) {

        dilip obj = new dilip();

        obj.start();

        for (int j = 0; j < 10; j++) {

            System.out.println("Main thread " + j);

            try {

                dilip.sleep(500);
            }
            catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}