package Synchronization;
class table {
    public synchronized void printtable(int n){
        for (int i =1;i<=10;i++) {
            System.out.println(n*i);
        }
        }
    }
  class thread1 extends Thread{
    table t ;
    public thread1(table t){
        this.t=t;
    }
    public void run(){
        t.printtable(4);
    }
  }
class thread2 extends Thread{
    table t ;
    public thread2(table t){
        this.t=t;
    }
    public void run(){
        t.printtable(45);
    }
}


public class methodlevelsyn2 {
    public static void main(String[] args) {
        table t =new table();
        thread1 t1 =new thread1(t);
        thread1 t2 =new thread1(t);
        thread2 t3 =new thread2(t);
        t1.start();
        t3.start();

    }

}
