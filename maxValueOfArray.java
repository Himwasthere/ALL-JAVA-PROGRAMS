public class maxValueOfArray {
    // taking maximum value from array!!
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 89, 7, 8, 9, 23, 4, 5, 6, 7, 56, 72 };

        System.out.println(maxVal(arr));
    }

    static int maxVal(int[] arr) {

        if (arr == null) {
            return -1;
        }

        int maxval = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxval) {
                maxval = arr[i];
            }
        }
        System.out.print("THE MAX ELEMENT OF THE ARRAY IS -------->");
        return maxval;
    }
}
