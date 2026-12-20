import java.util.Scanner;

public class Countdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = " "+ n;// string me convert kr diye
        System.out.println(s.length());
        String str ="56343245";
        int number = Integer.parseInt(str);
        System.out.println(number+1);


    }
}
