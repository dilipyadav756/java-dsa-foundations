package Exceptionhandling;

public class multipletryblock {
    public static void main(String[] args) {
        try {
            int a=10;
            int b=0;
            int c = a/b;
            System.out.println(c);
        }catch (ArithmeticException e){
            System.out.println("Arithmetic Exception");
        }
        try{
            int a [] = {1,2,3,4,5};
            System.out.println(a[9]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array index out of bounds");
        }
    }
}
