package Exceptionhandling;

public class main {
    public  static void main(String[] args) {
        int a[] = new int[5];
        System.out.println("hii guys ");
//       try{
//           System.out.println(a[9]);
//       } catch(ArrayIndexOutOfBoundsException e){
//           System.out.println("tried to access the out of bound ");
//           System.out.println(e.getMessage());
//           System.out.println(e);
//           System.out.println(e.getStackTrace());
//       }

//    }
        try {
            int result = 10/0;
        } catch (Exception e) {
            System.out.println("handle the exception ");
        }}}