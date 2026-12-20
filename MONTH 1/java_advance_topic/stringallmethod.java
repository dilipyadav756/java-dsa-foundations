public class stringallmethod {

    public static void main(String[] args) {

        String s = "Programming";

        // Print complete string
        System.out.println("String: " + s);

        // Find length
        System.out.println("Length: " + s.length());

        // Access first character
        System.out.println("First: " + s.charAt(0));

        // Access last character
        System.out.println("Last: " + s.charAt(s.length() - 1));

        // Extract substring
        System.out.println("Substring: " + s.substring(0, 4));

        // Convert to uppercase
        System.out.println("Uppercase: " + s.toUpperCase());

        // Convert to lowercase
        System.out.println("Lowercase: " + s.toLowerCase());

        // Traverse string
        for (int i = 0; i < s.length(); i++) {
            System.out.println(s.charAt(i));
        }
    }
}

