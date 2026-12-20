package Exceptionhandling;

public class throwdemo {
    public static void main(String[] args) {
        System.out.println(10/0);
        throw new ArithmeticException("Invalid operation");
    }
}
