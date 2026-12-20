package patternprinting;

import java.util.Scanner;

public class SMALLALPHABET {
    public static void main(String[] args) {
        System.out.println("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++){
            for (int j = 1; j <= n; j++){
                char ch = (char)('a'+i -1);
                System.out.print(ch +" ");

            }
            System.out.println();
        }


    }
}
