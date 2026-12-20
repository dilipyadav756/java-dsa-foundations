package Synchronization;
 class msg {
     public void show (String name){
         ;;;;;;;;//100loc
         synchronized (this){
             for (int i = 0; i < 10; i++) {
                 System.out.println("hii"+name);
             }
         }


     }
 }
 class ourthread extends Thread{
     msg m ;
     String name ;
     ourthread (msg m,String  name ){
         this.name=name;
         this.m=m;
     }
     public void run(){
         m.show (name);
     }
 }
public class blocksynchronized {
     public static void main(String[] args) {
 msg m1=new msg();
 ourthread t1=new ourthread(m1,"tullaa");
 ourthread t2=new ourthread(m1,"tfdl");
 t1.start();
 t2.start();
     }
}
