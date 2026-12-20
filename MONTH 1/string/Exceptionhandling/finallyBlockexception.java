package Exceptionhandling;

public class finallyBlockexception {
    public static void main(String[] args) {
        int a [] = new int[5];
        System.out.println("hello workd");
        try{
            System.out.println(a[2]);
        }catch (Exception e ){
            System.out.println("Exception handling ");

        }finally{
         // kewal ek hi bar likhte ha
            System.out.println("finally block always excute if error occur or not ");
        }
    }
}
