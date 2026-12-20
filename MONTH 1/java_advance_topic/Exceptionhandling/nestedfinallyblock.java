package Exceptionhandling;

public class nestedfinallyblock {
    public static void main(String[] args) {
      try {
          String a = "ankit";
          System.out.println(a.toUpperCase());

      }catch(Exception e){
          System.out.println(e);
      }finally{
          try{
              System.out.println(10/2);
          }catch(ArithmeticException e){
              System.out.println(e);
          } finally{
              System.out.println("main method ended ");
          }
      }
    }
}
