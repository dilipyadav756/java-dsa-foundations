package Exceptionhandling;

public class trycatch1 {
    public static void main(String[] args) {
        String str1 = "ankit";
        try{
            int a = Integer.parseInt(str1);
            System.out.println(a);
        } catch (NumberFormatException e) {
            System.out.println("String " + str1 + " is not convert into a number");
        }
        System.out.println("main method end ");
    }
}
