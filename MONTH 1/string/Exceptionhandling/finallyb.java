package Exceptionhandling;

public class finallyb {
    public static void main(String[] args) {
        try{
            System.out.println("learn coding");
            int a =20;
            int b =0;
            int c =a/b;

        }catch(ArithmeticException e){
            System.out.println("camt divide byzero");
        }
        finally{
            System.out.println("finally");
        }
        System.out.println("main method end ");
    }
}
