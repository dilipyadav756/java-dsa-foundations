public class PrintAllSubString {
    public static void main(String[] args) {
        String name ="programming";
        for (int i = 0; i <= name.length(); i++) {
            for (int j = i+1; j <= name.length(); j++) {
                System.out.println(name + " " + j + " " + name.substring(i, j));
            }

        }
    }
}















