package Synchronization;
class bus implements Runnable{
    int available =1,passenger ;
    bus(int passenger){
        this.passenger=passenger;
    }
    public synchronized void  run(){

        String name = Thread.currentThread().getName();
        if (available==passenger){
            System.out.println("seat reaserved by "+name);
            available = available - passenger;
        }else {
            System.out.println("sorry not available");
        }

    }
}
public class synchronization1 {
    public static void main(String[] args){
        bus b1=new bus(1);
        Thread t1=new Thread(b1);
        Thread t2=new Thread(b1);
        Thread t3=new Thread(b1);
        t1.setName("ram");
        t2.setName("mohan");
        t3.setName("rohan");
        t1.start();
        t2.start();
        t3.start();
    }
}
