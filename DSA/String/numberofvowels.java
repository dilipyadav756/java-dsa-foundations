import java.util.Scanner;

public class numberofvowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int n = str.length();
        System.out.println(n);
        char[] arr = str.toCharArray();
        System.out.println(arr.length);
        System.out.println(arr[8]);

    }
}
