package Exceptionhandling;
import java.io.IOException;
import java.util.*;
public class Throwsandthrow {
    static void readData() throws IOException{
        throw new IOException("Unable to read data");
    }
    public static void main (String [] args) {
        try{
            readData();
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter age");

        try{
            int age =sc.nextInt();
            if (age>100){
                throw new myexception("my error is throw");
            }}
            catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }



class myexception extends Exception{
    public myexception( String message){
        super(message);
    }

}