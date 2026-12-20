package linearsearch;

public class StringSearching {
    public static boolean search(String s, char target) {
        if (s.length() == 0){
            return false;

        }
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == target){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String  s = "kkunal";
        char target = 'd';

        System.out.println(search(s, target));

    }
}
