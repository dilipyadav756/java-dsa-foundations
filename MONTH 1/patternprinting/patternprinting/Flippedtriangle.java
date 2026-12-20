package patternprinting;

import java.util.Scanner;

public class Flippedtriangle {
    public static void main(String[] args) {
        System.out.println("Printing flippedtriangle");
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        for (int i = 1; i <= n; i++) {// // Decides how many rows will be printed
            for (int j =n; j>=i;j--){ // Decides how many elements will be printed in each row
//System.out.print(" * ");// star flipped kiye hai

                // fliiped karenge number
              // System.out.print(j);// different number flipped karna
               // System.out.print(i); //same number flipped karna hai

     char ch = (char)('A' +j -1);// same  Alphabet flipped karye hai
      System.out.print(ch); //
              //  char ch = (char)( 'A' +i -1);
               // System.out.print(ch);
          }
            System.out.println();
        }
    }
}
