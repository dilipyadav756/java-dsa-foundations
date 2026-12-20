package patternprinting;

import java.util.Scanner;

public class rectangleandsquare {
    public static void main(String[] args) {
        System.out.println("printing rectangle ");
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the side of the rectangle");
        int row = sc.nextInt();
        int col = sc.nextInt();
        for (int i =1; i<=row;i++){
            for (int j =1; j<=col;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
