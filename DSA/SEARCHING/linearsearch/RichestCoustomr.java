package linearsearch;

public class RichestCoustomr {

    public static void main(String args[]) {

        int[][] arr = {
                {1, 2, 3},
                {3, 4, 5}
        };

        int ans = maximumwealth(arr);
        System.out.println(ans);
    }

    // person == row
    // account == column

    public static int maximumwealth(int[][] accounts) {

        int ans = Integer.MIN_VALUE;

        for (int person = 0; person < accounts.length; person++) {

            int rowsum = 0;

            for (int account = 0; account < accounts[person].length; account++) {

                rowsum = rowsum + accounts[person][account];
            }

            if (rowsum > ans) {
                ans = rowsum;
            }
        }

        return ans;
    }
}