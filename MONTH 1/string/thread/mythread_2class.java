package thread;
class mythr extends Thread{
    public mythr(String name){
        super(name);
    }
    public void run(){
//        while(true){
//            System.out.println("i am thread ");
//        }
    }
}
public class mythread_2class {
    public static void main(String[] args){

        mythr t1 = new mythr("t1");
        mythr t2 = new mythr("t2");


        t1.start();
        System.out.println(" thread id is "+t1.getId());
        t2.start();
        System.out.println(" thread id is "+t2.getId());
    }
}
