package thread;
class y extends Thread{
    public void run(){
        System.out.println("is alive method program");
    }
}
public class Isalive {
    public static void main(String[] args)   {
        y t1 = new y();
        y t2 = new y();
        System.out.println(t1.isAlive());
        t1.start();
        try{
            t1.join();
        } catch(InterruptedException e){}
        System.out.println(t1.isAlive());

        t2.start();
        System.out.println(t2.isAlive());
    }
    //Step-by-step execution
     // System.out.println(t1.isAlive());false kyu aaaya
    //1. t1.start() → Thread t1 start ho jayega.
    //2. t1.join() → Main thread wait karega jab tak t1 complete nahi hota.
    //3. t1 apna run() method complete karega.
    //4. Main thread execution resume karega.
    //5. t1.isAlive() → false return karega.
}
