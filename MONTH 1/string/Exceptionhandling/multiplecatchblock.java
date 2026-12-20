package Exceptionhandling;

public class multiplecatchblock {
    public static void main(String[] args) {
        try {
            int a=10;
            int b=0;
            int c = a/b;
            System.out.println(c);
            int arr[] =  {10,20,20,30,4,55,2};
            System.out.println(arr[2]);
            String str = "ankit ";
            System.out.println(str.toUpperCase());
        }catch (ArithmeticException e){
            System.out.println("Arithmetic Exception");
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array index out of bounds");
        } catch (ArrayStoreException e){
            System.out.println("Array store exception");
        }
        catch(NullPointerException e){
            System.out.println("NullPointer Exception");
        }
        catch (Exception e){
        System.out.println("Exception");}
        System.out.println("main method end ");
    }

}
