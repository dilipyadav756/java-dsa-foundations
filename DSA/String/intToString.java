import java.util.Scanner;

public class intToString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        String s = " ";//empty string

//        s+=n; method 1 to convert int to string
        // method 2
        String s =Integer.toString(n);

        System.out.println(s);
    }
}
