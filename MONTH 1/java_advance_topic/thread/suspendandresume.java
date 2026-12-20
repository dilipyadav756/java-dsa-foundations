package thread;
class x extends Thread
{
    public void run()
    {
        String name = Thread.currentThread().getName();

        for(int i=0;i<=3;i++){
            System.out.println(name+":");
            Thread.yield();
        }
    }
}
public class suspendandresume {
    public static void main(String[] args)
    {
        x t2 = new x();
        x t3 = new x();
        x t4 = new x();
t2.setName("AA");
        t2.start();
t3.setName("BB");
t3.start();


        }

    }

