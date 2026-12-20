public class stringbuilder {
    public static void main(String[] args) {

            StringBuilder sb = new StringBuilder("Java");

            // Add characters at the end
            sb.append(" DSA");
            System.out.println(sb);

            // Insert at index 0
            sb.insert(0, "Learn ");
            System.out.println(sb);

            // Change character at index 0
            sb.setCharAt(0, 'l');
            System.out.println(sb);

            // Delete characters from index 0 to 5
            // End index is excluded
            sb.delete(0, 5);
            System.out.println(sb);

            // Reverse the sequence
            sb.reverse();
            System.out.println(sb);

            // Convert StringBuilderc2 into String
            String result = sb.toString();

            System.out.println(result);
        }
    }

