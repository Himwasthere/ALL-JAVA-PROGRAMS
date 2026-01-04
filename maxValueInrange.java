public class maxValueInrange {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 23, 4, 55, 76, 39, 15 };

        System.out.println(maxInRange(arr, 3, 7));

    }

    static int maxInRange(int[] arr, int start, int end) {

        if (end < start) {
            return -1;
        }

        if (arr == null) {
            return -1;
        }
        int maxinrange = arr[start];

        for (int i = start; i <= end; i++) {
            if (arr[i] > maxinrange) {
                maxinrange = arr[i];
            }
        }
        return maxinrange;
    }

}
