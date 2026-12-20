public class FrequencyArray {
    static void main(String[] args) {
        String s = "banana";

                int[] freq = new int[26];

                // Count character frequencies
                for (int i = 0; i < s.length(); i++) {

                    char ch = s.charAt(i);

                    int index = ch - 'a';

                    freq[index]++;
                }

                // Print frequencies
                for (int i = 0; i < 26; i++) {

                    if (freq[i] > 0) {

                        char ch = (char) (i + 'a');

                        System.out.println(ch + " = " + freq[i]);
                    }
                }
            }
        }

