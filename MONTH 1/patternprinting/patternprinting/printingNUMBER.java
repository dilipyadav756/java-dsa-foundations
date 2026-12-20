package patternprinting;

import java.util.Scanner;

public class printingNUMBER {
    public static void main(String args[]){
        System.out.println("NUMBERS PRINTING");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1;i<=n;i++){
            for (int j=1;j<=n;j++){
                System.out.print(i +" ");
            }
            System.out.println();
        }

    }
}
