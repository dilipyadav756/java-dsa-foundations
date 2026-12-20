package patternprinting;

import java.util.Scanner;

public class NUMBERTRIANGLE {
    public static void main (String args[]){
        System.out.println("PRINTING NUMBER TRIANGLE");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++){
            for (int j = 1; j <= i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
