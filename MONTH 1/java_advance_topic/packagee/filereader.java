package packagee;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class filereader {

    public static void main(String[] args) {

        try {

            FileReader r = new FileReader(
                    "/Users/dilipyadav/Desktop/test.txt"
            );

            Scanner sc = new Scanner(r);

            while (sc.hasNextLine()) {

                System.out.println(sc.nextLine());

            }

            sc.close();

        }
        catch(IOException e) {

            System.out.println("Exception occurred: " + e.getMessage());

        }
    }
}