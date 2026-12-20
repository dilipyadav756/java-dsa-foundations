package linearsearch;

public class MaxValuein2D {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int ans = maxValuein2D(arr);
        System.out.println("Maximum value is " + ans);
        int min = minValuein2D(arr);
        System.out.println("Minimum value is " + min);

    }

    public static int maxValuein2D(int[][] arr) {
        int maximum = arr[0][0];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (maximum < arr[i][j]) {
                    maximum = arr[i][j];

                }
            }
        }
        return maximum;
    }

    public static int minValuein2D(int[][] arr) {
        int minimumvalue = arr[0][0];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (minimumvalue > arr[i][j]) {
                    minimumvalue = arr[i][j];

                }
            }
        }
        return minimumvalue;

    }
}
