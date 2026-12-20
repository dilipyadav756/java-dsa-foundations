public class nullponterException {
    public static void main(String[] args) {
        String str = "kajkajb";
        try {
            System.out.println(str.toUpperCase());
        }
        catch (NullPointerException e) {
            System.out.println("null cant be casted ");
        }

    }
}
