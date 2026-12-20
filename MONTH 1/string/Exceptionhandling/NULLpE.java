package Exceptionhandling;

public class NULLpE {
    public  static void main(String[] args) {
        String name=null;
        try {
            System.out.println(name.toUpperCase());
        }catch(NullPointerException e){
            System.out.println("numm cant be casted");
        }
    }
}
