package generics;

public class main {
    public static void main(String[] args) {
        SIMPLEBOXWITHOUTGENRICS box = new SIMPLEBOXWITHOUTGENRICS();
        box.set("hii");
        System.out.println( box.get());

    }
}
// Normal Box class kisi bhi type ka object accept kar rahi hai. Compiler ko pata nahi hai ki hum kis type ka data expect kar rahe hain.
//
//Isliye type-related error runtime par aa sakta hai.