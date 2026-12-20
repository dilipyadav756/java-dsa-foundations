package Exceptionhandling;

public class nestedtry {
    public static void main(String[] args) {
        try{
            try{
                int a [] ={1,2,3,4,5};
                System.out.println(a[2]);
            }catch (ArithmeticException e){
                System.out.println("Arithmetic Exception");

            }

        }catch (Exception e){
            System.out.println("Exception");

        }
        System.out.println("main method end ");
    }
}
