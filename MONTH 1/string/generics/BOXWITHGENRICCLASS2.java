package generics;

import java.util.Scanner;

public class BOXWITHGENRICCLASS2 {
    public  static void main(String[] args) {
   // GENERICBOXCLASS<Integer> b = new GENERICBOXCLASS<>();
//    b.set(100);
//    b.set(102);
//    Integer num = b.get();

       // System.out.println(num);


        // string
//        GENERICBOXCLASS<String> gen = new GENERICBOXCLASS<>();
//        gen.set("hi and hello every body ");
//        String s = gen.get();
//        System.out.println(s);
        GENERICBOXCLASS<Double> gen = new GENERICBOXCLASS<>();
        gen.set(904856.4325);
        double sds = gen.get();
    }
}
