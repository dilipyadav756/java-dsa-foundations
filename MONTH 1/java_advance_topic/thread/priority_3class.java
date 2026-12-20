package thread;

import static java.lang.Thread.currentThread;
import static java.lang.Thread.interrupted;

class MyThread1 extends Thread{
    public void run (){
        System.out.println("finding priority of thread ");
        for(int i =0; i<10;i++){
            System.out.println(i+" is ");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
public class priority_3class {
     public static void main (String args[]){
         MyThread1 t1 = new MyThread1();
         MyThread1 t2 = new MyThread1();
         MyThread1 t3 = new MyThread1();
         t1.setPriority(Thread.MAX_PRIORITY);
         t2.setPriority(Thread.MIN_PRIORITY);
         t3.setPriority(Thread.NORM_PRIORITY);
         t1.start();
        t2.start();
        try{
            t2.join();

        }catch(Exception e){

        }


         t3.start();
         System.out.println("hi"+currentThread());
         System.out.println("finding priority of thread " +t1.getPriority());
         System.out.println("finding priority of thread " +t2.getPriority());
         System.out.println("finding priority of thread " +t3.getPriority());
         System.out.println("priority is "+t1.getName());
         System.out.println("priority is "+t2.isAlive());
     }

}

