package ENUM;

public class method {
    public static void main(String[] args) {
        System.out.println("Hello World");
        System.out.println(enummethod.MONDAY.ordinal());
        System.out.println(enummethod.TUESDAY.ordinal());
        System.out.println(enummethod.WEDNESDAY.ordinal());
        System.out.println(enummethod.valueOf("TUESDAY"));
       for (enummethod m : enummethod.values()){
           System.out.println(m);
       }
    }
}
