package Exceptionhandling;

import java.awt.dnd.DragGestureEvent;
import java.util.Scanner;
class divisionbyZeroException extends Exception{
    public divisionbyZeroException(String message){
        super( message );
    }
}


public class LAB7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("enter a number");
            int a = sc.nextInt();
            System.out.println("enter another number");
            int b = sc.nextInt();

            if (b==0){
                throw new divisionbyZeroException("disvison by zero is not possible the why duffer u did change .i will give a chance to do it again");
            }
            int result  = a/b;
            System.out.println("final ans is "+ result);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("main method always excute if error occur or not ");
        }
        System.out.println("program continue .....2");

    }
}
