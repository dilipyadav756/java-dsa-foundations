package thread;
class A extends Thread
{
    public void run()
    { String n = Thread.currentThread().getName();
       try{
           for (int i = 0; i < 10; i++){
               System.out.println(i);
               Thread.sleep(1000);
           }
       } catch(InterruptedException e){}
    }
}

public class sleepmethod {
    public static void main(String[] args)
    {
        A t1 = new A();
        A t2 = new A();
        t1.start();
        t2.start();
        t1.setName("thread A");
        t2.setName("thread B");


    }
}
