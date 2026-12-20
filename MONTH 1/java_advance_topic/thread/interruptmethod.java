package thread;
class l1 extends Thread{
    public void run(){
        try {
            for (int i =0; i<5; i++){
        System.out.println("t1 thread is running");

                Thread.sleep(1000);//waiting for 1 sec
            } }catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
}
public class interruptmethod {
    public static void main(String[] args){
        l1 t1 = new l1();
        t1.start();
        t1.interrupt();
    }
}
