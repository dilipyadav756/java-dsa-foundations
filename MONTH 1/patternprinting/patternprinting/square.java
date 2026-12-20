package patternprinting;

import java.util.Scanner;

public class square {
    public static void main(String[] args) {
        System.out.println("Square");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // in square roe and col are both same
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }

}
