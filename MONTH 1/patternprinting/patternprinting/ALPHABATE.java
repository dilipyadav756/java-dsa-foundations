package patternprinting;

import java.util.Scanner;

public class ALPHABATE {
    public static void main(String[] args) {
        System.out.println("ALPHABATE");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                char ch = (char) ('A' + i - 1);
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}
