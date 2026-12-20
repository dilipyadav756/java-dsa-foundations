package Exceptionhandling;
class t{
    void div(int a,int b) throws ArithmeticException{
        if (b==0){
            throw new ArithmeticException();
        }
        else {
            System.out.println(a/b);
        }
    }
}
public class test {
    public static void main(String[] args){
    t a =new t();
//method 1 one to solve this best is m1
    try {
        a.div(5,0);
    }catch (ArithmeticException e){
        System.out.println("the value of b is zero");
    }

//        a.div(5,0);
//        System.out.println("main method executed");
}}
